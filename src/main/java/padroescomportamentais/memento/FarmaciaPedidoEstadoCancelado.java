package padroescomportamentais.memento;

public class FarmaciaPedidoEstadoCancelado implements FarmaciaPedidoEstado {

    private FarmaciaPedidoEstadoCancelado() {}
    private static FarmaciaPedidoEstadoCancelado instance = new FarmaciaPedidoEstadoCancelado();

    public static FarmaciaPedidoEstadoCancelado getInstance() {
        return instance;
    }

    @Override
    public String getNomeEstado() {
        return "Cancelado";
    }
}
