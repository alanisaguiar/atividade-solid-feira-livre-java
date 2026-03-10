# Refatoração SOLID - Projeto de Feira Livre
### Aluna: Alanis Aguiar Bitencourt
## Introdução:
Esse trabalho foi desenvolvido como parte da disciplina Arquitetura de Sistemas, com o objetivo de aplicar na prática os princípios SOLID de desenvolvimento orientado a objetos.
## Objetivo:
Refatorar o sistema aplicando os princípios SOLID buscando melhorar:
- Organização do código
- Desacoplamento
- Manutenção
- Extensibilidade
## Princípios Aplicados:
### SRP
A Classe ProcessadorPedidoRuim foi dividida em serviços específicos:
- FinalizadorPedidoService
- ServicoPagamento
- ImpressoraCupom
- NotificadorPedido
- PedidoRepository
### OCP
Descontos e pagamentos passaram a usar estratégia, permitindo adicionar novos sem modificar código existente.
### ISP
A interface PagamentoGateway foi substituída por ProcessadorPagamento com apenas:
- Codigo()
- Pagar()
### DIP 
FinalizadorPedidoService depende de abstrações e recebe dependências por construtor.
### LSP
EntregaNormal e EntregaExpressa implementam CalculadoraPrazoEntrega.
