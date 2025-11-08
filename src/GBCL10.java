import java.util.Scanner;

public class GBCL10 {
    public static void main(String[] args) {
        System.out.println("**********************************************");
        System.out.println("Aluna: Geovana Brasil - RA:0025657            ");
        System.out.println("Classe GBLC10 - Ano bissexto                  ");
        System.out.println("**********************************************");

        System.out.println("Abaixo o restante do código");
        System.out.println("Seja bem vindo ao programa!");

        int ano;

        System.out.print("Digite um ano: ");
        Scanner captura = new Scanner(System.in);
        ano = captura.nextInt();
        System.out.println();

        // Regras do ano bissexto:
        // - É divisível por 4;
        // - NÃO é divisível por 100, exceto se também for divisível por 400.
        if ((ano % 4 == 0 && ano % 100 != 0) || (ano % 400 == 0)) {
            System.out.println(ano + " é um ano bissexto!");
            System.out.println();
        } else {
            System.out.println(ano + " não é um ano bissexto.");
            System.out.println();
        }

        System.out.println("Tchau :)");
    }
}
