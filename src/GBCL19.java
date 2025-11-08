import java.util.Scanner;

public class GBCL19 {
    public static void main(String[] args) {
        System.out.println("*******************************************************");
        System.out.println("Aluna: Geovana Brasil - RA:0025657                     ");
        System.out.println("Classe GBLC19 - Verificar se um número é primo.        ");
        System.out.println("*******************************************************");

        System.out.println("Abaixo o restante do código");
        System.out.println("Seja bem vindo ao programa!");

        System.out.print("Digite um número: ");
        Scanner captura = new Scanner(System.in);
        int numero = captura.nextInt();

        int divisores = 0;

        // Conta quantos divisores o número possui
        for (int i = 1; i <= numero; i++) {
            if (numero % i == 0) {
                divisores++;
            }
        }

        // Um número primo tem exatamente dois divisores: 1 e ele mesmo
        if (divisores == 2) {
            System.out.println(numero + " é um número primo!");
        } else {
            System.out.println(numero + " NÃO é um número primo.");
        }

        System.out.println();
        System.out.println("Tchau :)");
    }
}
