import java.util.Scanner;

public class GBCL26 {
    public static void main(String[] args) {
        System.out.println("*******************************************************");
        System.out.println("Aluna: Geovana Brasil - RA:0025657                     ");
        System.out.println("Classe GBLC26- Número primo com while.                 ");
        System.out.println("*******************************************************");

        System.out.println("Abaixo o restante do código");
        System.out.println("Seja bem vindo ao programa!");

        System.out.print("Digite um número: ");
        Scanner captura = new Scanner(System.in);
        int numero = captura.nextInt();

        int divisor = 1;
        int contadorDivisores = 0;

        while (divisor <= numero) {
            if (numero % divisor == 0) {
                contadorDivisores++;
            }
            divisor++;
        }

        if (contadorDivisores == 2) {
            System.out.println(" O número " + numero + " é primo!");
        } else {
            System.out.println(" O número " + numero + " não é primo.");
        }

        System.out.println();
        System.out.println("Tchau :)");
    }
}
