package feira.solucao.pagamento;

public interface ProcessadorPagamento {
    String codigo();
    void pagar(double valor);
}

// Define o contrato comum para diferentes formas de pagamento: adiciona novos tipos de pagamento sem alterar o sistema principal
// ISP: interface pequena contendo apenas o comportamento necessário
// OCP: novos meios de pagamento podem ser criados implementando esta interface
// DIP: serviços dependem da abstração e não das classes concretas