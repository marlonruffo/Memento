package padroescomportamentais.memento;

public class FarmaciaPedidoEstadoAguardandoPagamento implements FarmaciaPedidoEstado {

    private FarmaciaPedidoEstadoAguardandoPagamento() {}
    private static FarmaciaPedidoEstadoAguardandoPagamento instance = new FarmaciaPedidoEstadoAguardandoPagamento();

    public static FarmaciaPedidoEstadoAguardandoPagamento getInstance() {
        return instance;
    }

    @Override
    public String getNomeEstado() {
        return "Aguardando Pagamento";
    }
}
