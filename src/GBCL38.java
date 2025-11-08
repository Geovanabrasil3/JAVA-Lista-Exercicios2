import java.util.Scanner;

public class GBCL38 {
    public static void main(String[] args) {
        System.out.println("*******************************************************");
        System.out.println("Aluna: Geovana Brasil - RA:0025657                     ");
        System.out.println("Classe GBLC38- Confirmar saída com 's'                 ");
        System.out.println("*******************************************************");

        System.out.println();

        System.out.println("Abaixo o restante do código");
        System.out.println("Seja bem vindo ao programa!");
        System.out.println();

        char opcao;

        do {
            System.out.println("\n===== MENU =====");
            System.out.println("1 - Mostrar mensagem");
            System.out.println("2 - Fazer algo interessante");
            System.out.println("3 - Outra opção qualquer");
            System.out.print("Deseja sair? (s/n): ");
            Scanner captura = new Scanner(System.in);
            opcao = captura.next().toLowerCase().charAt(0); // lê apenas o primeiro caractere

            if (opcao != 's') {
                System.out.println(" Você escolheu continuar!");
            }

        } while (opcao != 's'); // repete enquanto o usuário não digitar 's'

        System.out.println(" Saindo do programa... Até logo!");

        System.out.println();
        System.out.println("Tchau :)");
    }
}
