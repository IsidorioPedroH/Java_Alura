import java.util.Random;
import java.util.Scanner;

public class Exercicio13_JogoAdivinhacao {
    public static void main(String[] args) {

        Scanner s = new Scanner(System.in);

        Random aleatorio = new Random();
        
        int numeroGerado = aleatorio.nextInt(100);

        int tentativas = 1;

        int numeroInserido = 0;

        System.out.println("Bem vindo ao Jogo da Adivinhação!");
        System.out.println("Você tem 5 tentativas para acertar o numero!");

        for (int i = 1; i < 6; i++) {
            System.out.println("Tentativa " + i);

            numeroInserido = s.nextInt();

            if(numeroInserido == numeroGerado){

                break;
            }

            else if(numeroInserido > numeroGerado){

                System.out.println("Ops,você precisa de um numero menor!");
            }
            else{

                System.out.println("Ops,você precisa de um numero maior!");
            }
            tentativas++;

        }
           if(numeroInserido == numeroGerado){
            System.out.println("PARABENS,VOCÊ ACERTOU :) ");
            System.out.println("O NUMERO REALMENTE ERA : " + numeroGerado);
            System.out.println("Tentativas = " + tentativas);
           }
           else{
            System.out.println("Que pena,você perdeu :( ");
            System.out.println("O numero correto era : " + numeroGerado);
            System.out.println("Tentativas = " + tentativas);
           }

            
            s.close();
    }
    
}
