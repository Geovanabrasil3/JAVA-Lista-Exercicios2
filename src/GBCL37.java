import java.util.Scanner;

public class GBCL37 {
    public static void main(String[] args) {
        System.out.println("*******************************************************");
        System.out.println("Aluna: Geovana Brasil - RA:0025657                     ");
        System.out.println("Classe GBLC37- Soma até o número ser múltiplo de 10    ");
        System.out.println("*******************************************************");

        System.out.println();

        System.out.println("Abaixo o restante do código");
        System.out.println("Seja bem vindo ao programa!");
        System.out.println();

        int numero, soma=0;


        do {
            System.out.print("Digite um número: ");
            Scanner captura  = new Scanner(System.in);
            numero = captura.nextInt();

            soma += numero; // soma o número digitado

            if (numero % 10 != 0) {
                System.out.println("Número não é múltiplo de 10, continue...");
            }

        } while (numero % 10 != 0); // repete enquanto não for múltiplo de 10

        System.out.println(" Você digitou um múltiplo de 10!");
        System.out.println(" Soma total dos números digitados: " + soma);

        System.out.println();
        System.out.println("Tchau :)");
    }
}
