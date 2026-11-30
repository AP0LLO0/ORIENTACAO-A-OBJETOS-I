import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class Transportadora implements ImportacaoArquivos {
    private static final int TAMANHO = 1000;

    private EncomendaNormal[] normais = new EncomendaNormal[TAMANHO];
    private EncomendaExpressa[] expressas = new EncomendaExpressa[TAMANHO];
    private int qtdNormais = 0;
    private int qtdExpressas = 0;

    @Override
    public void carregarConfiguracoes(String arqConfig) {
        try (BufferedReader br = new BufferedReader(new FileReader(arqConfig))) {
            String linha = br.readLine(); // cabeçalho
            while ((linha = br.readLine()) != null) {
                if (linha.trim().isEmpty()) continue;
                String[] c = linha.split(";");
                String sigla = c[1].trim();
                double preco = Double.parseDouble(c[2].trim().replace(",", "."));
                if (sigla.equals("EN")) {
                    EncomendaNormal.setPrecoKg(preco);
                } else if (sigla.equals("EE")) {
                    EncomendaExpressa.setPrecoKgExpressa(preco);
                }
            }
            System.out.println("Configurações carregadas com sucesso.");
        } catch (IOException | RuntimeException e) {
            System.out.println("Erro ao carregar configurações: " + e.getMessage());
        }
    }

    @Override
    public void importarDados(String arqDadosEntrada) {
        int lidas = 0;
        try (BufferedReader br = new BufferedReader(new FileReader(arqDadosEntrada))) {
            String linha = br.readLine(); // cabeçalho
            while ((linha = br.readLine()) != null) {
                if (linha.trim().isEmpty()) continue;
                try {
                    String[] c = linha.split(";", -1);
                    int nro = Integer.parseInt(c[0].trim());
                    String data = c[1].trim();
                    String tipo = c[2].trim();
                    double peso = Double.parseDouble(c[4].trim().replace(",", "."));

                    if (tipo.equals("EN")) {
                        if (qtdNormais >= TAMANHO) {
                            System.out.println("Vetor de normais cheio. Pedido " + nro + " ignorado.");
                            continue;
                        }
                        normais[qtdNormais++] = new EncomendaNormal(nro, data, peso);
                        lidas++;
                    } else if (tipo.equals("EE")) {
                        if (qtdExpressas >= TAMANHO) {
                            System.out.println("Vetor de expressas cheio. Pedido " + nro + " ignorado.");
                            continue;
                        }
                        int prazo = Integer.parseInt(c[3].trim());
                        String fone = c.length > 5 ? c[5].trim() : "";
                        expressas[qtdExpressas++] = new EncomendaExpressa(nro, data, peso, prazo, fone);
                        lidas++;
                    } else {
                        System.out.println("Tipo desconhecido, linha ignorada: " + linha);
                    }
                } catch (RuntimeException e) {
                    System.out.println("Linha inválida ignorada: " + linha);
                }
            }
            System.out.println(lidas + " encomendas importadas.");
        } catch (IOException e) {
            System.out.println("Erro ao ler arquivo: " + e.getMessage());
        }
    }

    public void exibirNormais() {
        System.out.println("--- Encomendas Normais ---");
        for (int i = 0; i < qtdNormais; i++) {
            System.out.println(normais[i]);
        }
    }

    public void exibirExpressas() {
        System.out.println("--- Encomendas Expressas ---");
        for (int i = 0; i < qtdExpressas; i++) {
            System.out.println(expressas[i]);
        }
    }
}
