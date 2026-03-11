package feira.solucao.cupom;

import feira.solucao.domain.Pedido;

public class ImpressoraTermica implements ImpressoraCupom {

    @Override
    public void imprimir(Pedido pedido, double total) {
        System.out.println("Cupom impresso. Total: R$ " + total);
    }
}

// Realiza a impressão do cupom em uma implementação concreta: exibe o cupom do pedido
// SRP: tem apenas uma responsabilidade (imprimir o cupom)
// DIP: implementa a abstração ImpressoraCupom, permitindo substituição sem alterar quem usa a interface