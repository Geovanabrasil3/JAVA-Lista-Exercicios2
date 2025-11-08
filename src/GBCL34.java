import java.util.Scanner;

public class GBCL34 {
    public static void main(String[] args) {
        System.out.println("*******************************************************");
        System.out.println("Aluna: Geovana Brasil - RA:0025657                     ");
        System.out.println("Classe GBLC34- Pedir senha até acertar                 ");
        System.out.println("*******************************************************");

        System.out.println();

        System.out.println("Abaixo o restante do código");
        System.out.println("Seja bem vindo ao programa!");
        System.out.println();

        int senha;

        do {
            System.out.print("Digite a senha: ");
            Scanner captura = new Scanner(System.in);
            senha = captura.nextInt();

            if (senha != 1111) {
                System.out.println(" Senha incorreta! Tente novamente.");
            }

        } while (senha != 1111); // repete enquanto a senha for incorreta

        System.out.println(" Acesso liberado!");

        System.out.println();
        System.out.println("Tchau :)");
    }
}
