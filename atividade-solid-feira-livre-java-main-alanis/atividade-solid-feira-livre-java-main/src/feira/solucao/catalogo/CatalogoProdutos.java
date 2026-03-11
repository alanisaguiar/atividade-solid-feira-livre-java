package feira.solucao.catalogo;
import feira.solucao.domain.Produto;
import java.util.LinkedHashMap;
import java.util.Map;

public class CatalogoProdutos {

    private final Map<Integer, Produto> produtos = new LinkedHashMap<>();

    public CatalogoProdutos() {
        produtos.put(1, new Produto("Banana", 5.0));
        produtos.put(2, new Produto("Tomate", 8.0));
        produtos.put(3, new Produto("Cenoura", 6.5));
        produtos.put(4, new Produto("Batata", 7.0));
        produtos.put(5, new Produto("Maçã", 9.0));
    }

    public void listarProdutos() {
        System.out.println("\n=== PRODUTOS DISPONÍVEIS ===");
        for (Map.Entry<Integer, Produto> entry : produtos.entrySet()) {
            System.out.println(
                entry.getKey() + " - " +
                entry.getValue().getNome() +
                " | R$ " + entry.getValue().getPreco()
            );
        }
        System.out.println("============================");
    }

    public Produto buscarPorCodigo(int codigo) {
        return produtos.get(codigo);
    }

    public boolean existeCodigo(int codigo) {
        return produtos.containsKey(codigo);
    }
}