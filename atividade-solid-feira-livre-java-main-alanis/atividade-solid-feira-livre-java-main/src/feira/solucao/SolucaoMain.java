package feira.solucao;
import java.util.List;
import java.util.Scanner;
import feira.solucao.catalogo.CatalogoProdutos;
import feira.solucao.cupom.ImpressoraCupom;
import feira.solucao.cupom.ImpressoraTermica;
import feira.solucao.domain.Pedido;
import feira.solucao.domain.Produto;
import feira.solucao.entrega.CalculadoraPrazoEntrega;
import feira.solucao.entrega.EntregaExpressa;
import feira.solucao.entrega.EntregaNormal;
import feira.solucao.notificacao.NotificadorPedido;
import feira.solucao.notificacao.NotificadorWhatsApp;
import feira.solucao.pagamento.PagamentoBoleto;
import feira.solucao.pagamento.PagamentoCartao;
import feira.solucao.pagamento.PagamentoPix;
import feira.solucao.pagamento.ServicoPagamento;
import feira.solucao.repository.PedidoRepository;
import feira.solucao.repository.PedidoRepositoryMemoria;
import feira.solucao.service.FinalizadorPedidoService;

public class SolucaoMain {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        PedidoRepository repository = new PedidoRepositoryMemoria();
        ServicoPagamento pagamento = new ServicoPagamento(List.of(
                new PagamentoPix(),
                new PagamentoCartao(),
                new PagamentoBoleto()
        ));

        ImpressoraCupom impressora = new ImpressoraTermica();
        NotificadorPedido notificador = new NotificadorWhatsApp();

        FinalizadorPedidoService service =
                new FinalizadorPedidoService(repository, pagamento, impressora, notificador);

        CatalogoProdutos catalogo = new CatalogoProdutos();

        System.out.println("=== SISTEMA DA FEIRA LIVRE ===");

        System.out.print("Digite seu nome: ");
        String nome = scanner.nextLine();

        System.out.print("Digite seu telefone: ");
        String telefone = scanner.nextLine();

        Pedido pedido = new Pedido(nome);

        boolean continuar = true;

        while (continuar) {
            catalogo.listarProdutos();

            System.out.print("Escolha o código do produto: ");
            int codigoProduto = Integer.parseInt(scanner.nextLine());

            if (!catalogo.existeCodigo(codigoProduto)) {
                System.out.println("Produto inválido.");
                continue;
            }

            Produto produto = catalogo.buscarPorCodigo(codigoProduto);

            System.out.print("Digite a quantidade: ");
            int quantidade = Integer.parseInt(scanner.nextLine());

            pedido.adicionarItem(produto, quantidade);

            System.out.print("Deseja adicionar mais produtos? (S/N): ");
            String resposta = scanner.nextLine().trim().toUpperCase();
            continuar = resposta.equals("S");
        }

        System.out.println("\nFormas de pagamento:");
        System.out.println("1 - PIX");
        System.out.println("2 - CARTAO");
        System.out.println("3 - BOLETO");
        System.out.print("Escolha a forma de pagamento: ");
        int opcaoPagamento = Integer.parseInt(scanner.nextLine());

        String formaPagamento;
        switch (opcaoPagamento) {
            case 2:
                formaPagamento = "CARTAO";
                break;
            case 3:
                formaPagamento = "BOLETO";
                break;
            default:
                formaPagamento = "PIX";
                break;
        }

        System.out.println("\nTipos de entrega:");
        System.out.println("1 - NORMAL");
        System.out.println("2 - EXPRESSA");
        System.out.print("Escolha o tipo de entrega: ");
        int opcaoEntrega = Integer.parseInt(scanner.nextLine());

        CalculadoraPrazoEntrega entrega;
        String tipoEntrega;

        if (opcaoEntrega == 2) {
            entrega = new EntregaExpressa();
            tipoEntrega = "EXPRESSA";
        } else {
            entrega = new EntregaNormal();
            tipoEntrega = "NORMAL";
        }

        System.out.print("Digite a distância da entrega em km: ");
        int distanciaKm = Integer.parseInt(scanner.nextLine());

        double total = pedido.totalBruto();

        service.finalizar(pedido, total, formaPagamento, telefone);

        int prazoEntrega = entrega.calcularPrazo(distanciaKm);

        System.out.println("\n=== RESUMO DO PEDIDO ===");
        System.out.println("Cliente: " + nome);
        System.out.println("Telefone: " + telefone);
        System.out.println("Total do pedido: R$ " + total);
        System.out.println("Forma de pagamento: " + formaPagamento);
        System.out.println("Tipo de entrega: " + tipoEntrega);
        System.out.println("Prazo estimado: " + prazoEntrega + " dia(s)");

        scanner.close();
    }
}