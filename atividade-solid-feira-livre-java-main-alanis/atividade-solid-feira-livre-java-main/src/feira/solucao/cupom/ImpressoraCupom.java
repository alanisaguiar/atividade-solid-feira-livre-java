package feira.solucao.cupom;

import feira.solucao.domain.Pedido;

public interface ImpressoraCupom {
    void imprimir(Pedido pedido, double total);
}

// Define o contrato para impressão de cupom do pedido: permite trocar a forma de impressão sem alterar o serviço principal
// ISP: interface pequena e específica 
// DIP: nao precisa de implementacao concreta