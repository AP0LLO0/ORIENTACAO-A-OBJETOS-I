import java.io.BufferedReader;
import java.io.InputStreamReader;

public class Main {
    BufferedReader leitor = new BufferedReader(new InputStreamReader(System.in));
    public static void main(String[] args) {
        Main objeto = new Main();
        objeto.menu();
    }

    public void menu() throws Exception {
        int op;

        do {
            System.out.println("\n--------- MENU TRANSPORTADORA ---------\n");
            System.out.println("\n1 - Importar Arquivo de Encomendas\n");
            System.out.println("\n2 - Exibir Encomendas Normais\n");
            System.out.println("\n3 - Exibir Encomendas Expressas\n");
            System.out.println("\n0 - Sair do Programa\n");
            System.out.println("Escolha uma das Opções: ");

            try{
                op = Integer.parseInt(menu.nextLine().trim());
            } catch (NumberFormatException e) {
                op = -1;
            }

            switch (menu) {
                case 1:
                    System.out.print("Nome do Arquivo de Encomendas: ");
                    menu.importarDados(objeto.nextLine().trim());
                    break;
                case 2: 
                    menu.exibirNormais();
                    break;
                case 3:
                    menu.exibirExpressas();
                    break;
                default: 
                    System.out.println("Opção Inválida.");
                    break;
            }
        } while (op != 0);
        menu.close();
    }
}
