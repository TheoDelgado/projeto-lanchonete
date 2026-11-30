package lanchonete.pedido;

import lanchonete.cardapio.ItemCardapio;
import lanchonete.config.Configuracao;
import lanchonete.pagamento.EstrategiaPagamento;
import lanchonete.pedido.estado.PedidoEstado;
import lanchonete.pedido.estado.PedidoEstadoRecebido;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Observable;

/**
 * Pedido de delivery.
 *
 * - STATE: o comportamento (preparar, entregar, cancelar) depende do estado atual.
 * - OBSERVER: é o "observável"; toda mudança de estado avisa os observadores inscritos.
 * - STRATEGY: o valor final é calculado pela estratégia de pagamento escolhida.
 * - BUILDER: o construtor e os setters não são públicos; o pedido só é criado pelo PedidoBuilder.
 */
public class Pedido extends Observable {

    private int numero;
    private Cliente cliente;
    private String observacao = "";
    private List<ItemCardapio> itens = new ArrayList<ItemCardapio>();
    private EstrategiaPagamento pagamento;
    private PedidoEstado estado = PedidoEstadoRecebido.getInstance();

    Pedido() {
    }

    void setNumero(int numero) {
        this.numero = numero;
    }

    void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    void setObservacao(String observacao) {
        this.observacao = observacao;
    }

    void addItem(ItemCardapio item) {
        this.itens.add(item);
    }

    void setPagamento(EstrategiaPagamento pagamento) {
        this.pagamento = pagamento;
    }

    public int getNumero() {
        return numero;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public String getObservacao() {
        return observacao;
    }

    public List<ItemCardapio> getItens() {
        return Collections.unmodifiableList(itens);
    }

    public EstrategiaPagamento getPagamento() {
        return pagamento;
    }

    public float calcularSubtotal() {
        float subtotal = 0;
        for (ItemCardapio item : itens) {
            subtotal += item.getPreco();
        }
        return subtotal;
    }

    public float calcularTotal() {
        return pagamento.calcular(calcularSubtotal()) + Configuracao.getInstance().getTaxaEntrega();
    }

    public boolean preparar() {
        return estado.preparar(this);
    }

    public boolean entregar() {
        return estado.entregar(this);
    }

    public boolean cancelar() {
        return estado.cancelar(this);
    }

    public String getNomeEstado() {
        return estado.getNome();
    }

    public PedidoEstado getEstado() {
        return estado;
    }

    /**
     * Chamado pelos próprios estados ao fazer uma transição válida.
     * É aqui que o OBSERVER é disparado.
     */
    public void setEstado(PedidoEstado estado) {
        this.estado = estado;
        setChanged();
        notifyObservers();
    }
}
