package feira.solucao.pagamento;

public class PagamentoPix implements ProcessadorPagamento {

    @Override
    public String codigo() {
        return "PIX";
    }

    @Override
    public void pagar(double valor) {
        System.out.println("Pagamento PIX realizado: R$ " + valor);
    }
}

// Implementação do pagamento utilizando PIX: executa apenas a lógica específica desse tipo de pagamento
// SRP: responsabilidade única de processar pagamento via PIX
// OCP: novos pagamentos podem ser adicionados sem modificar esta classe