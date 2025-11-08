import java.util.Scanner;

public class GBCL22 {
    public static void main(String[] args) {
        System.out.println("*******************************************************");
        System.out.println("Aluna: Geovana Brasil - RA:0025657                     ");
        System.out.println("Classe GBLC22- Soma de números até digitar zero.       ");
        System.out.println("*******************************************************");

        System.out.println("Abaixo o restante do código");
        System.out.println("Seja bem vindo ao programa!");

        int numero;
        int soma = 0;

        System.out.print("Digite um número (0 para encerrar): ");
        Scanner captura = new Scanner(System.in);
        numero = captura.nextInt();

        while (numero != 0) { // repete enquanto o número for diferente de 0
            soma += numero;

            System.out.print("Digite outro número (0 para encerrar): ");
            numero = captura.nextInt();
        }

        System.out.println("A soma dos números digitados é: " + soma);

        System.out.println();
        System.out.println("Tchau :)");

    }
}
