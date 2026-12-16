import java.util.Scanner;

public class Exercicio17_Tabuada {

    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
       
        

        int numero = 0;
        int tabuada = 0;

        System.out.println("Digite um numero para ver a tabuada: ");

        numero = s.nextInt();
        System.out.println("o numero escolhido é: " + numero);

        for (int i = 0; i <=10; i++) {

            tabuada = numero * i;
            System.out.println(String.format("%d * %d = %d",numero,i,tabuada));
        }

        
       s.close();
    }
}
