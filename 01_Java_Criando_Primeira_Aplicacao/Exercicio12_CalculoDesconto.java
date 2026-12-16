public class Exercicio12_CalculoDesconto {

    public static void main(String[] args) {
        double precoOriginal = 100.50;
        double percentualDesconto = 10;
        double descontoEmReais = (percentualDesconto / 100.0) * precoOriginal;
        double novoPreco = precoOriginal - descontoEmReais;
        System.out.println("Preço original: R$" + precoOriginal);
        System.out.println("Desconto: R$" +descontoEmReais);
        System.out.println("Novo preço com desconto: R$" + novoPreco);
    }
    
}
