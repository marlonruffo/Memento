package padroescomportamentais.memento;

import java.util.ArrayList;
import java.util.List;

public class FarmaciaPedido {

    private FarmaciaPedidoEstado estado;
    private List<FarmaciaPedidoEstado> memento = new ArrayList<>();

    public FarmaciaPedidoEstado getEstado() {
        return this.estado;
    }

    public void setEstado(FarmaciaPedidoEstado estado) {
        this.estado = estado;
        this.memento.add(this.estado);
    }

    public void restauraEstado(int indice) {
        if (indice < 0 || indice > this.memento.size() - 1) {
            throw new IllegalArgumentException("Índice inválido");
        }
        this.estado = this.memento.get(indice);
    }

    public List<FarmaciaPedidoEstado> getEstados() {
        return memento;
    }
}
