import java.util.Scanner;

public class GBCL06 {
    public static void main(String[] args) {
        System.out.println("**********************************************");
        System.out.println("Aluna: Geovana Brasil - RA:0025657            ");
        System.out.println("Classe GBLC06 - Múltiplo de 3 e/ou 5           ");
        System.out.println("**********************************************");

        System.out.println("Abaixo o restante do código");
        System.out.println("Seja bem vindo ao programa!");

        System.out.println();

        System.out.print("Digite um número: ");
        Scanner captura = new Scanner(System.in);
        int numero = captura.nextInt();

        if (numero % 3 == 0 && numero % 5 == 0) {
            System.out.println("O número " + numero + " é múltiplo de 3 e de 5.");
        } else if (numero % 3 == 0) {
            System.out.println("O número " + numero + " é múltiplo de 3.");
        } else if (numero % 5 == 0) {
            System.out.println("O número " + numero + " é múltiplo de 5.");
        } else {
            System.out.println("O número " + numero + " não é múltiplo de 3 nem de 5.");
        }



    }
}
