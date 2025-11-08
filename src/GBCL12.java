import java.util.Scanner;

public class GBCL12 {
    public static void main(String[] args) {
        System.out.println("**********************************************");
        System.out.println("Aluna: Geovana Brasil - RA:0025657            ");
        System.out.println("Classe GBLC12 - Tabuada de um número          ");
        System.out.println("**********************************************");

        System.out.println("Abaixo o restante do código");
        System.out.println("Seja bem vindo ao programa!");

        int n, i, mult;

        System.out.print("Digite o número desejado: ");
        Scanner captura = new Scanner(System.in);
        n = captura.nextInt();

        for(i=0; i<=10; i++){
            mult = n*i;
            System.out.println(n + "x" + i + "=" + mult);

        }
        System.out.println();
        System.out.println("Tchau :)");
    }
}