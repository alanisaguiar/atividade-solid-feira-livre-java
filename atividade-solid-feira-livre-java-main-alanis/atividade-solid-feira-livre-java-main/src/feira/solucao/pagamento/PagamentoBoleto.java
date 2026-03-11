package feira.solucao.pagamento;

public class PagamentoBoleto implements ProcessadorPagamento {

    @Override
    public String codigo() {
        return "BOLETO";
    }

    @Override
    public void pagar(double valor) {
        System.out.println("Pagamento Boleto realizado: R$ " + valor);
    }
}

// Implementação do pagamento utilizando boleto: executa somente a lógica relacionada a esse meio de pagamento
// SRP: responsabilidade única de processar pagamento via boleto
// OCP: permite expansão do sistema de pagamento sem alterar classes existentes