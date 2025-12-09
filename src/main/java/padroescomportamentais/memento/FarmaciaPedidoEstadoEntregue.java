package padroescomportamentais.memento;

public class FarmaciaPedidoEstadoEntregue implements FarmaciaPedidoEstado {

    private FarmaciaPedidoEstadoEntregue() {}
    private static FarmaciaPedidoEstadoEntregue instance = new FarmaciaPedidoEstadoEntregue();

    public static FarmaciaPedidoEstadoEntregue getInstance() {
        return instance;
    }

    @Override
    public String getNomeEstado() {
        return "Entregue";
    }
}
