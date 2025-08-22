import java.util.ArrayList;
import java.util.List;
class Produto {
    private String nome;
    private double preco;
    private int quantidade;

    public Produto(String nome, double preco, int quantidade) {
        this.nome = nome;
        this.preco = preco;
        this.quantidade = quantidade;
    }

    @Override
    public String toString() {
        return String.format("Produto: %s (%d) - R$ %.2f", nome, quantidade, preco);
    }
}

public class exercicio3 {
    public static void main(String[] args) {
        List<Produto> produtos = new ArrayList<>();

        produtos.add(new Produto("Arroz", 5.99, 10));
        produtos.add(new Produto("Feijão", 6.49, 5));
        produtos.add(new Produto("Macarrão", 3.75, 8));
        produtos.add(new Produto("Leite", 4.30, 12));
        for (Produto p : produtos) {
            System.out.println(p);
        }
    }
}