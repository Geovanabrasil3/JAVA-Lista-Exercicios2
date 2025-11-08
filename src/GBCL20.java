import java.util.Scanner;

public class GBCL20 {
    public static void main(String[] args) {
        System.out.println("*******************************************************");
        System.out.println("Aluna: Geovana Brasil - RA:0025657                     ");
        System.out.println("Classe GBLC20- Verificar se um número é primo.        ");
        System.out.println("*******************************************************");

        System.out.println("Abaixo o restante do código");
        System.out.println("Seja bem vindo ao programa!");

        System.out.print("Digite quantos termos deseja ver: ");
        Scanner captura = new Scanner(System.in);
        int n = captura.nextInt();

        int primeiro = 0;
        int segundo = 1;

        System.out.println("Os " + n + " primeiros termos da sequência de Fibonacci são:");

        for (int i = 1; i <= n; i++) {
            System.out.print(primeiro + " ");

            int proximo = primeiro + segundo;
            primeiro = segundo;
            segundo = proximo;
        }

        System.out.println();
        System.out.println("Tchau :)");
    }
}
