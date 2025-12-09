package padroescomportamentais.memento;

public class FarmaciaPedidoEstadoPago implements FarmaciaPedidoEstado {

    private FarmaciaPedidoEstadoPago() {}
    private static FarmaciaPedidoEstadoPago instance = new FarmaciaPedidoEstadoPago();

    public static FarmaciaPedidoEstadoPago getInstance() {
        return instance;
    }

    @Override
    public String getNomeEstado() {
        return "Pago";
    }
}
