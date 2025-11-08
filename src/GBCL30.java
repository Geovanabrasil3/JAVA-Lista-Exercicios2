import java.util.Scanner;

public class GBCL30 {
    public static void main(String[] args) {
        System.out.println("*******************************************************");
        System.out.println("Aluna: Geovana Brasil - RA:0025657                     ");
        System.out.println("Classe GBLC30- Menu até escolher sair.                 ");
        System.out.println("*******************************************************");

        System.out.println();

        System.out.println("Abaixo o restante do código");
        System.out.println("Seja bem vindo ao programa!");
        System.out.println();

        int opcao = 0;

        while (opcao != 4) { // 4 será a opção de sair
            System.out.println("\n===== MENU =====");
            System.out.println("1 - Dizer Olá");
            System.out.println("2 - Mostrar Data");
            System.out.println("3 - Mostrar uma Mensagem");
            System.out.println("4 - Sair");
            System.out.print("Escolha uma opção: ");
            Scanner captura = new Scanner(System.in);
            opcao = captura.nextInt();

            if (opcao == 1) {
                System.out.println(" Olá, seja bem-vindo!");
            } else if (opcao == 2) {
                System.out.println("Hoje é um ótimo dia para programar!");
            } else if (opcao == 3) {
                System.out.println(" Continue praticando Java e você vai longe!");
            } else if (opcao == 4) {
                System.out.println(" Saindo do programa... Até logo!");
            } else {
                System.out.println(" Opção inválida! Tente novamente.");
            }
        }

        System.out.println();
        System.out.println("Tchau :)");
    }
}
