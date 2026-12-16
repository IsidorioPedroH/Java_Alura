
public class Exercicio10_PrecoProduto {

    public static void main(String[] args) {
        double precoProduto = 15.99;
        int quantidade = 5;
        double valorTotal = precoProduto * quantidade;
        
        String mensagem = String.format( "O valor total é igual a R$ " + valorTotal);

        System.out.println(mensagem);
    }
    
}
