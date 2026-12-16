import java.util.Scanner;

public class Exercicio14_PositivoOuNegativo {

    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);

        int numero;

        System.out.println("Digite um numero : ");

        numero = s.nextInt();

        if(numero >= 0 ){

            System.out.println("Numero positivo!");
        }
        else {

            System.out.println("Numero negativo");
        }

        s.close();
    }
    
}
