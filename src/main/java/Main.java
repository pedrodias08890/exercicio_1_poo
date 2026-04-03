import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Produto> carrinho = new ArrayList<>();

        Produto p1 = new Produto("Sabonete", 3.50);

        Produto p2 = new Produto();
        p2.setNome("Óleo");
        p2.setPreco(7.50);

        Produto p3 = new Produto();
        p3.setNome("Salgadinho");
        p3.setPreco(4.50);

        Produto p4 = new Produto("Sorvete", 32.00);

        carrinho.add(p1);
        carrinho.add(p2);
        carrinho.add(p2);
        carrinho.add(p2);
        carrinho.add(p3);
        carrinho.add(p4);

        double soma = 0.0;

        for (Produto produto : carrinho) {
            System.out.println("Nome: " + produto.getNome() + ", Preço: " + produto.getPreco());
            soma = soma + produto.getPreco();
        }
        System.out.println("Valor total: " + soma);
    }
}