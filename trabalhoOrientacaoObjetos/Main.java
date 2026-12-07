import java.io.BufferedReader;
import java.io.InputStreamReader;

public class Main {
    
    private BufferedReader leitor = new BufferedReader(new InputStreamReader(System.in));
    private Transporte transporte = new Transporte();

    public static void main(String[] args) throws Exception {
        Main app = new Main();
        app.iniciar();
    }

    // Solicita o arquivo de configuracao antes de abrir o menu principal
    public void iniciar() throws Exception {
        System.out.print("Informe o arquivo de configuracao: ");
        String arqConfig = leitor.readLine().trim(); // lê o que o usuário escreve até apertar Enter. "trim() remove os espaços"
        transporte.carregarConfiguracoes(arqConfig); // aqui chama o metodo da classe transporte com o nome do arquivo para ele abrir o CSV e setar os valores.
        menu(); // volta para o loop do menu.
    }

    public void menu() throws Exception {
        int op;

        do {
            System.out.println("\n--------- MENU TRANSPORTADORA ---------");
            System.out.println("1 - Importar Arquivo de Encomendas");
            System.out.println("2 - Exibir Encomendas Normais");
            System.out.println("3 - Exibir Encomendas Expressas");
            System.out.println("0 - Sair do Programa");
            System.out.print("Escolha uma das Opcoes: ");

            // Evita que letras ou entrada vazia quebrem o programa com NumberFormatException
            try {
                op = Integer.parseInt(leitor.readLine().trim());
            } catch (NumberFormatException e) {
                op = -1;
            }

            // Direciona a opcao escolhida para o metodo correspondente em Transporte
            switch (op) {
                case 1:
                    System.out.print("Nome do Arquivo de Encomendas: ");
                    String arqEncomendas = leitor.readLine().trim();
                    transporte.importarDados(arqEncomendas);
                    break;
                case 2:
                    transporte.exibirNormais();
                    break;
                case 3:
                    transporte.exibirExpressas();
                    break;
                case 0:
                    System.out.println("Encerrando o programa...");
                    break;
                default:
                    System.out.println("Opcao Invalida.");
                    break;
            }
        } while (op != 0);
        
        leitor.close();
    }
}

