import java.util.Scanner;

public class GBCL09 {
    public static void main(String[] args) {
        System.out.println("**********************************************");
        System.out.println("Aluna: Geovana Brasil - RA:0025657            ");
        System.out.println("Classe GBLC09 - Ordem crescente (três números)");
        System.out.println("**********************************************");

        System.out.println("Abaixo o restante do código");
        System.out.println("Seja bem vindo ao programa!");

        Scanner captura = new Scanner(System.in);

        System.out.print("Digite o primeiro número: ");
        int n1 = captura.nextInt();

        System.out.print("Digite o segundo número: ");
        int n2 = captura.nextInt();

        System.out.print("Digite o terceiro número: ");
        int n3 = captura.nextInt();

        // Ordena os números em ordem crescente
        if (n1 > n2) {
            int temp = n1;
            n1 = n2;
            n2 = temp;
        }

        if (n1 > n3) {
            int temp = n1;
            n1 = n3;
            n3 = temp;
        }

        if (n2 > n3) {
            int temp = n2;
            n2 = n3;
            n3 = temp;
        }

        System.out.println("A sequência crescente é: " + n1 + ", " + n2 + ", " + n3);
        System.out.println();
        System.out.println("Tchau :)");

    }
}
