import java.util.Scanner;

public class GBCL05 {
    public static void main(String[] args) {
    System.out.println("**********************************************");
    System.out.println("Aluna: Geovana Brasil - RA:0025657            ");
    System.out.println("Classe GBLC05 - Notas e aprovação             ");
    System.out.println("**********************************************");

    System.out.println("Abaixo o restante do código");
    System.out.println("Seja bem vindo ao programa!");

    System.out.println();

    int nota;

        System.out.print("Digite sua nota: ");
        Scanner captura = new Scanner(System.in);
        nota = captura.nextInt();

        if(nota < 6) {
            System.out.println("Ifelizmente você não passou :(");
        }else if(nota >= 6) {
            System.out.println("Parabéns você passou!");
        }

        System.out.println("tchau :)");

   }
}
