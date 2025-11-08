import java.util.Scanner;

public class GBCL33 {
    public static void main(String[] args) {
        System.out.println("*******************************************************");
        System.out.println("Aluna: Geovana Brasil - RA:0025657                     ");
        System.out.println("Classe GBLC33- Menu com opção de sair                  ");
        System.out.println("*******************************************************");

        System.out.println();

        System.out.println("Abaixo o restante do código");
        System.out.println("Seja bem vindo ao programa!");
        System.out.println();

        int opcao;

        do {
            System.out.println("\n===== MENU =====");
            System.out.println("1 - Mensagem");
            System.out.println("2 - Sair");
            System.out.print("Escolha uma opção: ");
            Scanner captura = new Scanner(System.in);
            opcao = captura.nextInt();

            if (opcao == 1) {
                System.out.println(" Você escolheu a mensagem!");
            } else if (opcao == 2) {
                System.out.println(" Saindo do programa... Até logo!");
            } else {
                System.out.println(" Opção inválida! Tente novamente.");
            }

        } while (opcao != 2); // repete até o usuário escolher 2
    }
}
