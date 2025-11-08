import java.util.Scanner;

public class GBCL27 {
    public static void main(String[] args) {
        System.out.println("*******************************************************");
        System.out.println("Aluna: Geovana Brasil - RA:0025657                     ");
        System.out.println("Classe GBLC27- Quantidade de números ímpares digitados ");
        System.out.println("*******************************************************");

        System.out.println();

        System.out.println("Abaixo o restante do código");
        System.out.println("Seja bem vindo ao programa!");
        System.out.println();

        int contador = 1; // controla quantos números foram digitados
        int impares = 0;  // conta os números ímpares

        while (contador <= 10) {
            System.out.print("Digite o " + contador + "º número: ");
            Scanner captura = new Scanner(System.in);
            int numero = captura.nextInt();

            if (numero % 2 != 0) { // se o resto da divisão por 2 for diferente de zero, é ímpar
                impares++;
            }

            contador++; // incrementa o contador
        }

        System.out.println("Você digitou " + impares + " números ímpares.");

        System.out.println();
        System.out.println("Tchau :)");

    }
}