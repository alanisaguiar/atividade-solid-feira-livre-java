package feira.solucao.repository;

import feira.solucao.domain.Pedido;

public class PedidoRepositoryMemoria implements PedidoRepository {

    @Override
    public void salvar(Pedido pedido) {
        System.out.println("Pedido salvo em memória");
    }
}

// Implementação de armazenamento de pedidos em memória: simula persistência durante a execução do sistema
// SRP: responsável apenas por salvar pedidos em memória
// DIP: implementa a abstração PedidoRepository