package feira.solucao.service;
import feira.solucao.domain.Pedido;
import feira.solucao.cupom.ImpressoraCupom;
import feira.solucao.notificacao.NotificadorPedido;
import feira.solucao.pagamento.ServicoPagamento;
import feira.solucao.repository.PedidoRepository;

public class FinalizadorPedidoService {

    private final PedidoRepository repository;
    private final ServicoPagamento pagamento;
    private final ImpressoraCupom impressora;
    private final NotificadorPedido notificador;

    public FinalizadorPedidoService(
            PedidoRepository repository,
            ServicoPagamento pagamento,
            ImpressoraCupom impressora,
            NotificadorPedido notificador) {

        this.repository = repository;
        this.pagamento = pagamento;
        this.impressora = impressora;
        this.notificador = notificador;
    }

    public void finalizar(Pedido pedido, double total, String formaPagamento, String telefone) {

        pagamento.pagar(formaPagamento, total);
        repository.salvar(pedido);
        impressora.imprimir(pedido, total);
        notificador.notificar(telefone, "Pedido finalizado. Total: " + total);
    }
}

// Serviço responsável por coordenar a finalização do pedido: executa pagamento, persistência, impressão e notificação
// SRP: classe responsável apenas por orquestrar o fluxo de finalização
// DIP: depende de abstrações (repository, pagamento, impressão e notificação)
// OCP: novas implementações podem ser adicionadas sem alterar esta classe