import java.util.Scanner;

public class GBCL03 {
    public static void main(String[] args) {
        System.out.println("**********************************************");
        System.out.println("Aluna: Geovana Brasil - RA:0025657            ");
        System.out.println("Classe GBLC03 - Maior de dois números         ");
        System.out.println("**********************************************");

        System.out.println("Abaixo o restante do código");
        System.out.println("Seja bem vindo ao programa!");

        System.out.println();

        int n1, n2, maior, menor;

        System.out.print("Digite o primeiro número: ");
        Scanner captura = new Scanner(System.in);
        n1 = captura.nextInt();

        System.out.print("Digite o segundo número: ");
        n2 = captura.nextInt();

        System.out.println();

        if (n1 > n2) {
            System.out.println("O maior número é: " + n1);
            System.out.println("O menor número é: " + n2);
        } else if (n2 > n1) {
            System.out.println("O maior número é: " + n2);
            System.out.println("O menor número é: " + n1);
        } else {
            System.out.println("Os dois números são iguais: " + n1);
        }

        System.out.println();
        System.out.println("Tchau :)");



    }
}
