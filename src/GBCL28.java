public class GBCL28 {
    public static void main(String[] args) {
        System.out.println("*******************************************************");
        System.out.println("Aluna: Geovana Brasil - RA:0025657                     ");
        System.out.println("Classe GBLC28- Soma dos pares entre 1 e 100.           ");
        System.out.println("*******************************************************");

        System.out.println();

        System.out.println("Abaixo o restante do código");
        System.out.println("Seja bem vindo ao programa!");
        System.out.println();

        int numero = 1;
        int soma = 0;

        while (numero <= 100) {
            if (numero % 2 == 0) {
                soma += numero;
            }
            numero++;
        }

        System.out.println("A soma dos números pares entre 1 e 100 é: " + soma);

        System.out.println();
        System.out.println("Tchau :)");
    }
}