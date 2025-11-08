import java.util.Scanner;

public class GBCL29 {
    public static void main(String[] args) {
        System.out.println("*******************************************************");
        System.out.println("Aluna: Geovana Brasil - RA:0025657                     ");
        System.out.println("Classe GBLC29- Contar dígitos de um número             ");
        System.out.println("*******************************************************");

        System.out.println();

        System.out.println("Abaixo o restante do código");
        System.out.println("Seja bem vindo ao programa!");
        System.out.println();

        System.out.print("Digite um número positivo: ");
        Scanner captura  = new Scanner(System.in);
        int numero = captura.nextInt();

        while (numero <= 0) {
            System.out.print("Número inválido! Digite um número POSITIVO: ");
            numero = captura.nextInt();
        }

        int contador = 0;
        int aux = numero;

        while (aux > 0) {
            aux = aux / 10; // remove o último dígito
            contador++;     // conta um dígito
        }

        System.out.println("O número " + numero + " tem " + contador + " dígito(s).");


        System.out.println();
        System.out.println("Tchau :)");
    }
}
