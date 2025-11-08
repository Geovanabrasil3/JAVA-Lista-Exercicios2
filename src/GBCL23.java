import java.util.Scanner;

public class GBCL23 {
    public static void main(String[] args) {
        System.out.println("*******************************************************");
        System.out.println("Aluna: Geovana Brasil - RA:0025657                     ");
        System.out.println("Classe GBLC23- Senha correta                           ");
        System.out.println("*******************************************************");

        System.out.println("Abaixo o restante do código");
        System.out.println("Seja bem vindo ao programa!");

        final String SENHA_CORRETA = "1234"; // senha definida
        String senhaDigitada = "";

        while (!senhaDigitada.equals(SENHA_CORRETA)) { // enquanto a senha estiver errada
            System.out.print("Digite a senha: ");
            Scanner captura = new Scanner(System.in);
            senhaDigitada = captura.nextLine();

            if (!senhaDigitada.equals(SENHA_CORRETA)) {
                System.out.println("Senha incorreta! Tente novamente.\n");
            }

        }
        System.out.println();
        System.out.println("Tchau :)");
    }
}
