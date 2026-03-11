package feira.solucao.pagamento;

public class PagamentoCartao implements ProcessadorPagamento {

    @Override
    public String codigo() {
        return "CARTAO";
    }

    @Override
    public void pagar(double valor) {
        System.out.println("Pagamento Cartão realizado: R$ " + valor);
    }
}

// Implementação do pagamento utilizando cartão: apenas a lógica necessária para esse tipo de pagamento
// SRP: classe responsável apenas pelo pagamento via cartão
// OCP: integra o sistema de pagamentos extensível