import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;

public class Transporte implements importacaoArquivos {
    private EncomendasNormais[] listaNormais = new EncomendasNormais[1000]; //Vetor com 1000 objetos do tipo encomendasNormais
    private EncomendasExpressas[] listaExpressas = new EncomendasExpressas[1000]; //Vetor com 1000 objetos do tipo encomendasExpressas
    private int totalNormais = 0; 
    private int totalExpressas = 0;

    private File localizarArquivo(String nomeArquivo) {
        File arquivo = new File(nomeArquivo); //tenta abrir o arquivo exatamente no caminho/pasta onde o terminal está rodando agora
        if (arquivo.exists()) {
            return arquivo;
        }
        File naPasta = new File("trabalhoOrientacaoObjetos", nomeArquivo);
        if (naPasta.exists()) { //se não achou no diretório atual, procura dentro da subpasta trabalhoOrientacaoObjetos
            return naPasta;
        }
        return arquivo;
    }

    @Override
    public void carregarConfiguracoes(String arqConfig) {
        File arquivo = localizarArquivo(arqConfig); //chama o método auxiliar que acha o arquivo de configuração
        try (BufferedReader br = new BufferedReader(new FileReader(arquivo))) { //abre o arquivo para leitura usando um buffer de linha e garante que ele será fechado automaticamente ao final do bloco
            String linha;
             while ((linha = br.readLine()) != null) { //percorre o arquivo lendo uma linha por vez até chegar ao fim
                linha = linha.trim();
                if (linha.isEmpty() || linha.toLowerCase().startsWith("tipo encomenda")) { //se a linha estiver vazia ou for o cabeçalho (Tipo Encomenda;Sigla Tipo;Preco kg), o continue faz o while pular direto para a próxima linha sem tentar processar preço ali.
                    continue;
                }

                String[] dados = linha.split(";"); //divide a linha em partes usando ; como separador
                if (dados.length >= 3) { //confere se a linha tem pelo menos 3 colunas para evitar erro de índice fora do limite.
                    String tipo = dados[0].trim();
                    String sigla = dados[1].trim();
                    double valorKg = Double.parseDouble(dados[2].trim().replace(",", ".")); //pega o valor por quilo, troca vírgula por ponto (caso venha em formato BR) e converte o texto para double.

                    if (sigla.equalsIgnoreCase("EN") || tipo.equalsIgnoreCase("Normal")) {
                        EncomendasNormais.setPrecoKg(valorKg); //se for encomenda normal, grava esse valor no preço por kg da classe EncomendasNormais
                    } else if (sigla.equalsIgnoreCase("EE") || tipo.equalsIgnoreCase("Expressa")) {
                        EncomendasExpressas.setPrecokgExpressa(valorKg); //se for encomenda expressa, grava o valor no preço por kg da classe EncomendasExpressas.
                    }
                }
            }
            System.out.println("Configuracoes carregadas!");
        } catch (IOException | NumberFormatException e) {
            System.out.println("Falha ao ler configuracoes: " + e.getMessage());
        }
    }

    @Override
    public void importarDados(String arqDadosEntrada) {
        File arquivo = localizarArquivo(arqDadosEntrada);
        int inseridos = 0;

        try (BufferedReader br = new BufferedReader(new FileReader(arquivo))) {
            String linha; //abre o arquivo de dados para leitura e garante o fechamento automático ao terminar.
            while ((linha = br.readLine()) != null) { //lê uma linha do arquivo por vez até o final.
                linha = linha.trim();
                if (linha.isEmpty() || linha.toLowerCase().startsWith("nro pedido")) {
                    continue; //ignora linhas em branco e a linha de cabeçalho
                }

                String[] colunas = linha.split(";", -1); //divide a linha em colunas pelo ;. O -1 faz o Java manter posições vazias no final da linha
                if (colunas.length < 5) { //se a linha estiver incompleta/malformada com menos de 5 colunas, pula para a próxima linha sem quebrar o programa.
                    continue;
                }

                int pedido = Integer.parseInt(colunas[0].trim()); //lê o número do pedido como texto, tira espaços e converte para int.
                String data = colunas[1].trim();
                String tipo = colunas[2].trim();
                String prazoTexto = colunas[3].trim();
                double peso = Double.parseDouble(colunas[4].trim().replace(",", ".")); //troca vírgula por ponto caso exista e converte o peso para double
                String telefone = colunas.length >= 6 ? colunas[5].trim() : ""; //se existir a 6ª coluna, pega o telefone; se não existir, usa string vazia ""

                if (tipo.equalsIgnoreCase("EN") || tipo.equalsIgnoreCase("Normal")) {
                    if (totalNormais < listaNormais.length) {
                        listaNormais[totalNormais++] = new EncomendasNormais(pedido, data, peso);
                        inseridos++; //Cria new EncomendasNormais(pedido, data, peso), guarda em listaNormais[totalNormais++] (usa a posição atual e já soma 1 no contador) e incrementa inseridos
                    }
                } else if (tipo.equalsIgnoreCase("EE") || tipo.equalsIgnoreCase("Expressa")) {
                    if (totalExpressas < listaExpressas.length) {
                        int prazo = prazoTexto.isEmpty() ? 0 : Integer.parseInt(prazoTexto); //Converte o prazo para int
                        listaExpressas[totalExpressas++] = new EncomendasExpressas(pedido, data, peso, praz o, telefone);
                        inseridos++; //Cria new EncomendasNormais(pedido, data, peso), guarda em listaNormais[totalNormais++] (usa a posição atual e já soma 1 no contador) e incrementa inseridos
                    }
                }
            }
            System.out.println("Arquivo importado! Encomendas adicionadas: " + inseridos); //mostra quantos itens entraram nessa importação.
        } catch (IOException | NumberFormatException e) {
            System.out.println("Falha ao importar encomendas: " + e.getMessage());
        }
    }

    public void exibirNormais() {
        System.out.println("\n=== Lista de Encomendas Normais ===");
        if (totalNormais == 0) { //se ainda não entrou nenhuma encomenda normal, avisa o usuário e faz return para sair do método na hora.
            System.out.println("Nenhuma encomenda normal registrada.");
            return;
        }
        for (int i = 0; i < totalNormais; i++) { //percorre o vetor listaNormais apenas até totalNormais (evitando posições vazias/nulas que não foram preenchidas).
            System.out.println(listaNormais[i]); //imprime cada objeto, chamando automaticamente o toString() da EncomendasNormais
        }
    }

    public void exibirExpressas() {
        System.out.println("\n=== Lista de Encomendas Expressas ===");
        if (totalExpressas == 0) {
            System.out.println("Nenhuma encomenda expressa registrada.");
            return;
        }
        for (int i = 0; i < totalExpressas; i++) {
            System.out.println(listaExpressas[i]);
        }
    }
}
