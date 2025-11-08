import java.util.Scanner;

public class GBCL32 {
    public static void main(String[] args) {
        System.out.println("*******************************************************");
        System.out.println("Aluna: Geovana Brasil - RA:0025657                     ");
        System.out.println("Classe GBLC32- Tabuada de um número                    ");
        System.out.println("*******************************************************");

        System.out.println();

        System.out.println("Abaixo o restante do código");
        System.out.println("Seja bem vindo ao programa!");
        System.out.println();

        System.out.print("Digite um número para ver sua tabuada: ");
        Scanner captura = new Scanner(System.in);
        int numero = captura.nextInt();

        int i = 1;

        System.out.println("Tabuada do " + numero + ":");

        do {
            System.out.println(numero + " x " + i + " = " + (numero * i));
            i++;
        } while (i <= 10);

        System.out.println();
        System.out.println("Tchau :)");
    }
}
