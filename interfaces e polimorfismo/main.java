import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);
        Transportadora t = new Transportadora();

        System.out.print("Nome do arquivo de configuração: ");
        t.carregarConfiguracoes(sc.nextLine().trim());

        int op;
        do {
            System.out.println("\n1 - Importar arquivo de encomendas");
            System.out.println("2 - Exibir encomendas Normais");
            System.out.println("3 - Exibir encomendas Expressas");
            System.out.println("0 - Sair");
            System.out.print("Opção: ");
            try {
                op = Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                op = -1;
            }
            switch (op) {
                case 1:
                    System.out.print("Nome do arquivo de encomendas: ");
                    t.importarDados(sc.nextLine().trim());
                    break;
                case 2: t.exibirNormais(); break;
                case 3: t.exibirExpressas(); break;
                case 0: break;
                default: System.out.println("Opção inválida.");
            }
        } while (op != 0);
        sc.close();
    }
}
