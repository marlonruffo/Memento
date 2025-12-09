package padroescomportamentais.memento;

public class FarmaciaPedidoEstadoRegistrado implements FarmaciaPedidoEstado {

    private FarmaciaPedidoEstadoRegistrado() {}
    private static FarmaciaPedidoEstadoRegistrado instance = new FarmaciaPedidoEstadoRegistrado();

    public static FarmaciaPedidoEstadoRegistrado getInstance() {
        return instance;
    }

    @Override
    public String getNomeEstado() {
        return "Registrado";
    }
}
