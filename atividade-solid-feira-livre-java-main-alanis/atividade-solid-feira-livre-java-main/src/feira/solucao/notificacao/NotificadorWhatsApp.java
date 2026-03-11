package feira.solucao.notificacao;

public class NotificadorWhatsApp implements NotificadorPedido {

    @Override
    public void notificar(String telefone, String mensagem) {
        System.out.println("WhatsApp enviado para " + telefone + ": " + mensagem);
    }
}

// Implementação concreta de envio de notificação via WhatsApp: envia a mensagem ao cliente
// SRP: classe responsável somente pela notificação via WhatsApp
// DIP: implementa a interface NotificadorPedido permitindo substituição por outros canais