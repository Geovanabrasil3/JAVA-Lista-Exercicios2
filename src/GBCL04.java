import java.util.Scanner;

public class GBCL04 {

    public static void main(String[] args) {
        System.out.println("**********************************************");
        System.out.println("Aluna: Geovana Brasil - RA:0025657            ");
        System.out.println("Classe GBLC04 - Pode votar?                   ");
        System.out.println("**********************************************");

        System.out.println("Abaixo o restante do código");
        System.out.println("Seja bem vindo ao programa!");

        System.out.println();

        int idade;

        System.out.print("Digite a sua idade: ");
        Scanner captura = new Scanner(System.in);
        idade = captura.nextInt();

        if (idade < 16) {
            System.out.println("Com essa idade você não pode votar");
        }else if ((idade >= 16 && idade <=17) || (idade >= 70)) {
            System.out.println("O voto é facultativo");
        }else if(idade >=18 && idade < 70) {
            System.out.println("O voto é obrigatório");
        }

        System.out.println("tchau :)");
    }

}
