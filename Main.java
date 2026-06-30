import java.util.Scanner;

// Classe principal do programa
public class Main {

    public static void main(String[] args) {

        // Scanner para ler o teclado
        Scanner scanner = new Scanner(System.in);

        // Cria o objeto da classe FormatadorTelefone
        FormatadorTelefone formatador = new FormatadorTelefone();

        // Enquanto for verdadeiro, o programa continua executando
        while (true) {

            System.out.println("\n==================================");
            System.out.println("     FORMATADOR DE TELEFONE");
            System.out.println("==================================");

            System.out.println("Digite um telefone.");
            System.out.println("Digite 0 para sair.");

            System.out.print("\nTelefone: ");

            // Lê o telefone digitado
            String telefone = scanner.nextLine();

            // Se digitar 0, encerra o programa
            if (telefone.equals("0")) {

                System.out.println("\nPrograma encerrado!");

                break;
            }

            // Chama a classe responsável pela formatação
            String resultado = formatador.formatar(telefone);

            // Exibe o resultado
            System.out.println();
            System.out.println(resultado);

            System.out.println("\nPressione ENTER para continuar...");
            scanner.nextLine();

        }

        scanner.close();

    }

}