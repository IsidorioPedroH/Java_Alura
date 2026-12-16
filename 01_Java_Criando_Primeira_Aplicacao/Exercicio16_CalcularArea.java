import java.util.Scanner;

public class Exercicio16_CalcularArea {

    public static void main(String[] args) {
        
        Scanner s = new Scanner(System.in);

        

        int opcao;
    
        System.out.println("Escolha uma opcao : ");

        System.out.println("1. Calcular area do quadrado");

        System.out.println("2.Calcular area do circulo ");

        opcao = s.nextInt();

        switch (opcao) {

            case 1: 
        double area;

        double lado1;

        double lado2;

            System.out.println("Calcular area do quadrado!");

            System.out.println("Insira as medidas : ");

            System.out.println("Lado 1 : ");
            
            lado1 = s.nextDouble();

            System.out.println("Lado 2 : ");
            lado2 = s.nextDouble();

            area = lado1 * lado2;

            System.out.println("A area do quadrado é : " + area);
                
                break;
            
            case 2: 
            System.out.println("Calcular area do circulo!");

            System.out.println("Insira as medidas ");

             double raio = s.nextDouble();

        double areaC = Math.PI * Math.pow(raio, 2);

        System.out.printf("Área: " +  areaC);
                break;
                
            default: System.out.println("Opção indisponivel! Encerrado programa...");

                break;
        }

        s.close();
    
    }
    
}
