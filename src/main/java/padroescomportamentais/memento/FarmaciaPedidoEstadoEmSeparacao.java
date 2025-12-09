package padroescomportamentais.memento;

public class FarmaciaPedidoEstadoEmSeparacao implements FarmaciaPedidoEstado {

    private FarmaciaPedidoEstadoEmSeparacao() {}
    private static FarmaciaPedidoEstadoEmSeparacao instance = new FarmaciaPedidoEstadoEmSeparacao();

    public static FarmaciaPedidoEstadoEmSeparacao getInstance() {
        return instance;
    }

    @Override
    public String getNomeEstado() {
        return "Em Separação";
    }
}
