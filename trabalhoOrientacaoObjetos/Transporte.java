import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;

public class Transporte implements importacaoArquivos {
    private EncomendasNormais[] listaNormais = new EncomendasNormais[1000];
    private EncomendasExpressas[] listaExpressas = new EncomendasExpressas[1000];
    private int totalNormais = 0;
    private int totalExpressas = 0;

    private File localizarArquivo(String nomeArquivo) {
        File arquivo = new File(nomeArquivo);
        if (arquivo.exists()) {
            return arquivo;
        }
        File naPasta = new File("trabalhoOrientacaoObjetos", nomeArquivo);
        if (naPasta.exists()) {
            return naPasta;
        }
        return arquivo;
    }

    @Override
    public void carregarConfiguracoes(String arqConfig) {
        File arquivo = localizarArquivo(arqConfig);
        try (BufferedReader br = new BufferedReader(new FileReader(arquivo))) {
            String linha;
            while ((linha = br.readLine()) != null) {
                linha = linha.trim();
                if (linha.isEmpty() || linha.toLowerCase().startsWith("tipo encomenda")) {
                    continue;
                }

                String[] dados = linha.split(";");
                if (dados.length >= 3) {
                    String tipo = dados[0].trim();
                    String sigla = dados[1].trim();
                    double valorKg = Double.parseDouble(dados[2].trim().replace(",", "."));

                    if (sigla.equalsIgnoreCase("EN") || tipo.equalsIgnoreCase("Normal")) {
                        EncomendasNormais.setPrecoKg(valorKg);
                    } else if (sigla.equalsIgnoreCase("EE") || tipo.equalsIgnoreCase("Expressa")) {
                        EncomendasExpressas.setPrecokgExpressa(valorKg);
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
            String linha;
            while ((linha = br.readLine()) != null) {
                linha = linha.trim();
                if (linha.isEmpty() || linha.toLowerCase().startsWith("nro pedido")) {
                    continue;
                }

                String[] colunas = linha.split(";", -1);
                if (colunas.length < 5) {
                    continue;
                }

                int pedido = Integer.parseInt(colunas[0].trim());
                String data = colunas[1].trim();
                String tipo = colunas[2].trim();
                String prazoTexto = colunas[3].trim();
                double peso = Double.parseDouble(colunas[4].trim().replace(",", "."));
                String telefone = colunas.length >= 6 ? colunas[5].trim() : "";

                if (tipo.equalsIgnoreCase("EN") || tipo.equalsIgnoreCase("Normal")) {
                    if (totalNormais < listaNormais.length) {
                        listaNormais[totalNormais++] = new EncomendasNormais(pedido, data, peso);
                        inseridos++;
                    }
                } else if (tipo.equalsIgnoreCase("EE") || tipo.equalsIgnoreCase("Expressa")) {
                    if (totalExpressas < listaExpressas.length) {
                        int prazo = prazoTexto.isEmpty() ? 0 : Integer.parseInt(prazoTexto);
                        listaExpressas[totalExpressas++] = new EncomendasExpressas(pedido, data, peso, prazo, telefone);
                        inseridos++;
                    }
                }
            }
            System.out.println("Arquivo importado! Encomendas adicionadas: " + inseridos);
        } catch (IOException | NumberFormatException e) {
            System.out.println("Falha ao importar encomendas: " + e.getMessage());
        }
    }

    public void exibirNormais() {
        System.out.println("\n=== Lista de Encomendas Normais ===");
        if (totalNormais == 0) {
            System.out.println("Nenhuma encomenda normal registrada.");
            return;
        }
        for (int i = 0; i < totalNormais; i++) {
            System.out.println(listaNormais[i]);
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
