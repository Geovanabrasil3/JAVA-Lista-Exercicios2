import java.util.Scanner;

public class GBCL15 {
    public static void main(String[] args) {
        System.out.println("*******************************************************");
        System.out.println("Aluna: Geovana Brasil - RA:0025657                     ");
        System.out.println("Classe GBLC15 - Fatorial de um número.                 ");
        System.out.println("*******************************************************");

        System.out.println("Abaixo o restante do código");
        System.out.println("Seja bem vindo ao programa!");

        System.out.print("Digite um número: ");
        Scanner captura = new Scanner(System.in);
        int numero = captura.nextInt();

        long fatorial = 1; // Usa long para suportar valores grandes

        for (int i = 1; i <= numero; i++) {
            fatorial *= i;
        }

        System.out.println("O fatorial de " + numero + " é: " + fatorial);

        System.out.println();
        System.out.println("Tchau :)");

    }
}
