import java.util.Scanner;

public class Exercicio20_SaldoBancario {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String nome = "Pedro Henrique Martins Isidorio";

        String tipoConta = "Corrente";
        double saldo = 2500;

        double valor = 0;

        int opcao = 0;

         System.out.println("***********************\n");


    
         System.out.println("Dados iniciais do cliente ");

         System.out.println(" Nome do cliente : " + nome);

         System.out.println("Tipo de conta : " + tipoConta);

         System.out.println(String.format("Saldo inicial : %.2f%n",saldo));

         System.out.println("***********************");

        while(opcao != 4 ){
         System.out.println("    Operações   ");

         System.out.println("1 - Consultar Saldo");

         System.out.println("2 - Depositar valor");

         System.out.println("3 - Transferir Valor");

         System.out.println("4 - Sair");

                opcao = scanner.nextInt();
        
         switch (opcao) {
            case 1: System.out.println(String.format("Saldo : %.2f%n ", saldo));
                
                break; 
            case 2:  System.out.println("Qual o valor você deseja depositar? ");

            valor = scanner.nextDouble();

            if(valor > 0){

            
            saldo +=  valor;

            System.out.println(String.format("Saldo atualizado : %.2f%n ",saldo));
            }
            else{System.out.println("Deposito invalido!");}

            break;

            case 3: System.out.println("Qual valor deseja Transferir?");

                valor = scanner.nextDouble();

            if(valor > saldo || valor < 0 ){

                System.out.println("Não foi possivel esta Tranferencia!");
            }
            else{

                    System.out.println("Transferencia realizada com sucesso!");

                    saldo -= valor;

                    System.out.println(String.format("Saldo atualizado: %.2f%n ", saldo));
                }

                break;

            case 4: System.out.println("Encerrando operação...");
            
            break;

            default: System.out.println("Opcão invalida!");
                break;
            }
        }
            scanner.close();

         }

            
         }
        

         


        
    

