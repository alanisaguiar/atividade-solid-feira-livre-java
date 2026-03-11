package feira.solucao.pagamento;
import java.util.List;

public class ServicoPagamento {

    private final List<ProcessadorPagamento> processadores;

    public ServicoPagamento(List<ProcessadorPagamento> processadores) {
        this.processadores = processadores;
    }

    public void pagar(String codigo, double valor) {
        for (ProcessadorPagamento p : processadores) {
            if (p.codigo().equalsIgnoreCase(codigo)) {
                p.pagar(valor);
                return;
            }
        }

        throw new RuntimeException("Forma de pagamento não encontrada");
    }
}

// Serviço responsável por localizar e executar o tipo correto de pagamento: intermediário entre o sistema e os processadores de pagamento
// SRP: responsabilidade de gerenciar e delegar o pagamento
// OCP: novos pagamentos podem ser adicionados sem alterar esta classe
// DIP: depende da abstração ProcessadorPagamento