import java.util.Scanner;

public class GBCL39 {
    public static void main(String[] args) {
        System.out.println("*******************************************************");
        System.out.println("Aluna: Geovana Brasil - RA:0025657                     ");
        System.out.println("Classe GBLC39- Validar número entre 1 e 5              ");
        System.out.println("*******************************************************");

        System.out.println();

        System.out.println("Abaixo o restante do código");
        System.out.println("Seja bem vindo ao programa!");
        System.out.println();

        int numero;

        do {
            System.out.print("Digite um número entre 1 e 5: ");
            Scanner captura = new Scanner(System.in);
            numero = captura.nextInt();

            if (numero < 1 || numero > 5) {
                System.out.println(" Número inválido! Tente novamente.");
            }

        } while (numero < 1 || numero > 5); // repete até o número estar entre 1 e 5

        System.out.println(" Número válido! Você digitou: " + numero);

        System.out.println();
        System.out.println("Tchau :)");
    }
}
