package feira.solucao.repository;
import feira.solucao.domain.Pedido;

public interface PedidoRepository {
    void salvar(Pedido pedido);
}

// Define o contrato de persistência de pedidos: altera a forma de armazenamento sem modificar a lógica de negócio
// ISP: interface simples contendo apenas operações necessárias
// DIP: serviços dependem da abstração e não da implementação concreta