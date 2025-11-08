import java.util.Scanner;

public class GBCL35 {
    public static void main(String[] args) {
        System.out.println("*******************************************************");
        System.out.println("Aluna: Geovana Brasil - RA:0025657                     ");
        System.out.println("Classe GBLC35- Número positivo obrigatório             ");
        System.out.println("*******************************************************");

        System.out.println();

        System.out.println("Abaixo o restante do código");
        System.out.println("Seja bem vindo ao programa!");
        System.out.println();

        int numero;

        do {
            System.out.print("Digite um número positivo: ");
            Scanner captura = new Scanner(System.in);
            numero = captura.nextInt();

            if (numero <= 0) {
                System.out.println(" Número inválido! Tente novamente.");
            }

        } while (numero <= 0); // repete enquanto o número não for positivo

        System.out.println("Você digitou um número positivo: " + numero);

        System.out.println();
        System.out.println("Tchau :)");
    }
}
