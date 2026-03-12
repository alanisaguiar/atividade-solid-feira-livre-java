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

Cada classe passou a possuir apenas uma responsabilidade específica dentro do sistema.

---

### OCP
Descontos e pagamentos passaram a usar estratégia, permitindo adicionar novos sem modificar código existente.

Exemplo:

- PagamentoPix
- PagamentoCartao
- PagamentoBoleto

Novas formas de pagamento podem ser adicionadas criando novas classes que implementem a interface correspondente.

---

### ISP
A interface PagamentoGateway foi substituída por ProcessadorPagamento com apenas os métodos necessários:

- Codigo()
- Pagar()

Assim as implementações não precisam implementar métodos que não utilizam.

---

### DIP
FinalizadorPedidoService depende de abstrações e recebe dependências por construtor.

Isso permite trocar implementações sem alterar a lógica principal do sistema.

Exemplo de dependências injetadas:

- PedidoRepository
- ServicoPagamento
- ImpressoraCupom
- NotificadorPedido

---

### LSP
EntregaNormal e EntregaExpressa implementam CalculadoraPrazoEntrega.

Isso permite que ambas sejam utilizadas de forma intercambiável sem alterar o funcionamento do sistema.

---

## Estrutura do Projeto

O projeto foi dividido em dois pacotes principais:


### problemasolid
Contém o código original do sistema, que apresenta problemas de acoplamento e múltiplas responsabilidades.

Esse código foi mantido apenas como referência para comparação com a solução refatorada.

### solucao
Contém a nova arquitetura do sistema após a aplicação dos princípios SOLID.


---

## Melhorias Implementadas

Além da refatoração estrutural, foram implementadas melhorias no funcionamento do sistema.

Foi criado um **catálogo de produtos**, permitindo selecionar produtos disponíveis na feira.

O sistema também passou a permitir interação pelo terminal, onde o cliente pode:

- Informar nome
- Informar telefone
- Escolher produtos
- Definir quantidade
- Escolher forma de pagamento
- Escolher tipo de entrega

---

## Fluxo do Sistema

1. O usuário informa seus dados (nome e telefone)
2. O sistema apresenta o catálogo de produtos
3. O usuário seleciona os produtos desejados
4. O usuário escolhe a forma de pagamento
5. O usuário escolhe o tipo de entrega (normal ou expressa)
6. O sistema calcula o total do pedido
7. O sistema calcula o prazo estimado de entrega
8. O pedido é finalizado pelo FinalizadorPedidoService

Durante a finalização são executadas as seguintes ações:

- Processamento do pagamento
- Salvamento do pedido
- Impressão do cupom
- Envio de notificação ao cliente

---

## Conclusão

A aplicação dos princípios SOLID permitiu transformar um código inicialmente desorganizado em um sistema mais estruturado, modular e extensível.

A nova arquitetura facilita a manutenção do sistema e permite adicionar novas funcionalidades com menor impacto no código existente.
