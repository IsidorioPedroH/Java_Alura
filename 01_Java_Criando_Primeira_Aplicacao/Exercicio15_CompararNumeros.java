import java.util.Scanner;

public class Exercicio15_CompararNumeros {

    public static void main(String[] args) {
        

        Scanner s = new Scanner(System.in);

        int num1;
        int num2;

        System.out.println("Digite o primeiro numero : ");

        num1 = s.nextInt();

        System.out.println("Digite o segundo numero : ");

        num2 = s.nextInt();

        if(num1 == num2){

            System.out.println("Os numeros são iguais!");

        }
        else{

            System.out.println("Numeros diferentes");
            if(num1 > num2){

                System.out.println("O primeiro numero é maior");
            }
            else{

            System.out.println("O segundo numero é maior");
            }
        }

        s.close();
    }
    
}
