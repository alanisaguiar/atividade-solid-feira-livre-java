package feira.solucao.notificacao;

public interface NotificadorPedido {
    void notificar(String telefone, String mensagem);
}

// Define o contrato para envio de notificações: troca o canal de notificação sem alterar a lógica principal
// ISP: interface enxuta, contendo apenas a operação necessária para notificação do pedido
// DIP: o serviço principal depende desta abstração, e não de uma classe concreta