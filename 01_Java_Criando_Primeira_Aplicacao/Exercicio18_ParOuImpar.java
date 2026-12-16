import java.util.Scanner;

public class Exercicio18_ParOuImpar {

    public static void main(String[] args) {
        
        Scanner s = new Scanner(System.in);

        int numero = 0;

     System.out.println("Digite um numero: ");

     numero = s.nextInt();

       

        
     if(numero % 2 == 0){

        System.out.println(String.format("O numero %d é par!",numero));
        
     }

     else{
        System.out.println(String.format("O numero %d é impar!",numero));
     }

s.close();

    }
    
}
