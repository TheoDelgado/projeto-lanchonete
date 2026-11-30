# Lanchonete – pedidos de delivery com padrões de projeto

## O problema

Uma lanchonete recebe pedidos de delivery. O cardápio tem produtos, adicionais (bacon, queijo
extra) e combos; o cliente escolhe a forma de pagamento (que muda o valor); o pedido passa por
etapas (recebido, em preparo, entregue ou cancelado); e cliente e cozinha precisam ser avisados.

## Padrões usados e por quê

| Padrão | Classes | Problema que resolve |
|---|---|---|
| **Composite** | `ItemCardapio`, `Produto`, `Combo` | Um combo agrupa produtos (ou outros combos) e é tratado como um item único |
| **Decorator** | `AdicionalDecorator`, `Bacon`, `QueijoExtra` | Acrescenta preço e descrição a um item sem criar uma classe para cada combinação |
| **Strategy** | `EstrategiaPagamento`, `PagamentoPix`, `PagamentoCartao`, `PagamentoDinheiro` | Cada forma de pagamento calcula o valor de um jeito (Pix -5%, cartão +3%) |
| **Factory Method** | `PagamentoFactory` | Converte o texto `"Pix"` na estratégia certa; nova forma de pagamento = nova classe, sem mexer na fábrica |
| **Builder** | `PedidoBuilder` | O pedido tem vários campos, alguns opcionais, e validações; o `build()` impede pedido incompleto |
| **State** | `PedidoEstado` e os 4 estados | Cada estado define quais transições são válidas (não se cancela pedido em preparo) |
| **Observer** | `Pedido` (observável), `Cliente`, `Cozinha` | Cliente e cozinha são avisados automaticamente a cada mudança de estado |
| **Singleton** | `Configuracao` (e os estados) | Uma única configuração global (taxa de entrega e valor mínimo); estados não guardam dados e são compartilhados |
| **Facade** | `Lanchonete` | `fazerPedido(...)` esconde Factory, Builder e Observer atrás de uma única chamada |

## Como os padrões se conectam

```
Lanchonete.fazerPedido(cliente, "Pix", itens...)          <- FACADE
   |-- PagamentoFactory.obterPagamento("Pix")             <- FACTORY METHOD -> PagamentoPix (STRATEGY)
   |-- PedidoBuilder ... build()                          <- BUILDER (valida usando Configuracao, o SINGLETON)
   |-- pedido.addObserver(cliente / cozinha)              <- OBSERVER
   '-- retorna Pedido

itens: Produto, Bacon(Produto), Combo(...)                <- DECORATOR e COMPOSITE (mesma interface ItemCardapio)

pedido.preparar() / entregar() / cancelar()               <- STATE; cada transição válida dispara o OBSERVER
pedido.calcularTotal() = estratégia de pagamento aplicada ao subtotal + taxa de entrega (Configuracao)
```

## Diagrama de Classes

![Diagrama de Classes](DiagramaClasses.jpg)

As caixas tracejadas agrupam as classes por pacote e indicam o padrão de cada grupo:
`cardapio` (Composite + Decorator), `pagamento` (Strategy + Factory Method),
`pedido.estado` (State, com cada estado sendo um Singleton) e `pedido` (Observer).
`Pedido` é o centro do sistema: é construído pelo `PedidoBuilder`, usa uma estratégia de
pagamento, guarda os itens do cardápio, muda de estado e avisa os observadores.

## Diagrama de Estados

![Diagrama de Estados](DiagramaEstados.jpg)

O pedido nasce em **Recebido**. De lá pode ir para **Em preparo** (`preparar()`) ou **Cancelado**
(`cancelar()`). De **Em preparo** só pode ir para **Entregue** (`entregar()`): depois que a cozinha
começou, o cancelamento é recusado. **Entregue** e **Cancelado** são estados finais. Toda transição
válida notifica cliente e cozinha (`/ notify`); transições recusadas não mudam o estado nem notificam ninguém.

## Estrutura

```
src/main/java/lanchonete/
  Lanchonete.java
  config/     Configuracao
  cardapio/   ItemCardapio, Produto, Combo, AdicionalDecorator, Bacon, QueijoExtra
  pagamento/  EstrategiaPagamento, PagamentoPix, PagamentoCartao, PagamentoDinheiro, PagamentoFactory
  pedido/     Pedido, PedidoBuilder, Cliente, Cozinha
  pedido/estado/  PedidoEstado, PedidoEstadoRecebido, ...EmPreparo, ...Entregue, ...Cancelado
src/test/java/lanchonete/   (um teste para cada padrão)
```
