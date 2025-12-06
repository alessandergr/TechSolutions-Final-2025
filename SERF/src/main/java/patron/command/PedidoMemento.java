package patron.command;

// Clase inmutable que guarda el estado de un pedido en un momento exacto
public class PedidoMemento {
    private final String estado;
    private final double monto;

    public PedidoMemento(String estado, double monto) {
        this.estado = estado;
        this.monto = monto;
    }

    public String getEstado() { return estado; }
    public double getMonto() { return monto; }
}