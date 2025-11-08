import java.util.Scanner;

public class GBCL07 {
    public static void main(String[] args) {
        System.out.println("**********************************************");
        System.out.println("Aluna: Geovana Brasil - RA:0025657            ");
        System.out.println("Classe GBLC07 - Triângulo válido              ");
        System.out.println("**********************************************");

        System.out.println("Abaixo o restante do código");
        System.out.println("Seja bem vindo ao programa!");

        System.out.println();

        double a, b, c;

        System.out.print("Digite o lado A: ");
        Scanner captura = new Scanner(System.in);
        a = captura.nextDouble();

        System.out.print("Digite o lado B: ");
        b = captura.nextDouble();

        System.out.print("Digite o lado C: ");
        c = captura.nextDouble();

        // Regra para um triângulo ser válido:
        // a < b + c, b < a + c, c < a + b
        if (a < b + c && b < a + c && c < a + b) {
            System.out.println();
            System.out.println("Os lados formam um triângulo válido!");

            // Mostrado especificamente qual tipo é:
            if (a == b && b == c) {
                System.out.println("Tipo: Triângulo equilátero (todos os lados iguais).");
                System.out.println();
            } else if (a == b || a == c || b == c) {
                System.out.println("Tipo: Triângulo isósceles (dois lados iguais).");
                System.out.println();
            } else {
                System.out.println("Tipo: Triângulo escaleno (todos os lados diferentes).");
                System.out.println();
            }
        } else {
            System.out.println("Os lados NÃO formam um triângulo válido.");
            System.out.println();
        }

        System.out.println("Tchau :)");


    }
}
