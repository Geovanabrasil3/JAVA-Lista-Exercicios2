import java.util.Scanner;

public class GBCL02 {
    public static void main(String[] args) {
        System.out.println("**********************************************");
        System.out.println("Aluna: Geovana Brasil - RA:0025657            ");
        System.out.println("Classe GBLC02 - Par ou ímpar                  ");
        System.out.println("**********************************************");

        System.out.println("Abaixo o restante do código");
        System.out.println("Seja bem vindo ao programa!");

        System.out.println();

        int numero;

        System.out.println("Digite o número desejado: ");
        Scanner captura = new Scanner(System.in);
        numero = captura.nextInt();

        System.out.println();

        if(numero % 2 == 0){
            System.out.println("O número digitado é par");
        }else{
            System.out.println("O número digitado é ímpar");
        }
        System.out.println();
        System.out.println("Tcheu :)");
    }
}
