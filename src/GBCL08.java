import java.util.Scanner;

public class GBCL08 {
    public static void main(String[] args) {
        System.out.println("**********************************************");
        System.out.println("Aluna: Geovana Brasil - RA:0025657            ");
        System.out.println("Classe GBLC08 - Login simples                 ");
        System.out.println("**********************************************");

        System.out.println("Abaixo o restante do código");


        System.out.println();

        int senha = 8922;

        System.out.print("Digite a senha: ");
        Scanner captura = new Scanner(System.in);
        senha = captura.nextInt();

        if(senha == 8922) {
            System.out.println("Olá, seja bem vindo!");
        }else {
            System.out.println("Senha incorreta!!");
        }

        System.out.println("tchau :)");

    }
}
