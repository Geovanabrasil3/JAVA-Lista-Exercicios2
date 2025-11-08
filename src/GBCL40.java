import java.util.Scanner;

public class GBCL40 {
    public static void main(String[] args) {
        System.out.println("*******************************************************************");
        System.out.println("Aluna: Geovana Brasil - RA:0025657                                 ");
        System.out.println("Classe GBLC40- Ler números e mostrar o maior (até digitar negativo)");
        System.out.println("*******************************************************************");

        System.out.println();

        int numero;
        int maior = Integer.MIN_VALUE;

        System.out.println("Abaixo o restante do código");
        System.out.println("Seja bem vindo ao programa!");
        System.out.println();

        do {
            System.out.print("Digite um número (negativo para sair): ");
            Scanner captura = new Scanner(System.in);
            numero = captura.nextInt();

            if (numero >= 0) { // apenas positivos contam
                if (numero > maior) {
                    maior = numero;
                }
            }

        } while (numero >= 0); // repete enquanto o número não for negativo

        if (maior == Integer.MIN_VALUE) {
            System.out.println("Nenhum número positivo foi digitado.");
        } else {
            System.out.println("O maior número digitado foi: " + maior);
        }



        System.out.println();
        System.out.println("Tchau :)");
    }
}
