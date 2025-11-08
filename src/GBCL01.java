import java.util.Scanner;

public class GBCL01 {
    static void main(String[] args) {
        System.out.println("**********************************************");
        System.out.println("Aluna: Geovana Brasil - RA:0025657            ");
        System.out.println("Classe GBLC01 - Número positivo ou negativo     ");
        System.out.println("**********************************************");

        System.out.println("Abaixo o restante do código");
        System.out.println("Seja bem vindo ao programa!");

        System.out.println();

        int numero;

        System.out.println("Digite o número desejado: ");
        Scanner captura = new Scanner(System.in);
        numero = captura.nextInt();

        System.out.println();

        if(numero < 0){
            System.out.println("O número digitado é negativo");
        }else{
            System.out.println("O número digitado é positivo");
        }

        System.out.println("Tcheu :)");
    }
}
