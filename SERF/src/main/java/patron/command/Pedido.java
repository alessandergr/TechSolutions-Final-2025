package patron.command;

import org.springframework.stereotype.Component;

@Component
public class Pedido {
    private String estado = "NUEVO"; // Estados: NUEVO, PROCESADO, ENTREGADO
    private double monto = 0.0;

    // Método para guardar la "foto" actual (Memento)
    public PedidoMemento guardar() {
        return new PedidoMemento(estado, monto);
    }

    // Método para restaurar la foto antigua (Undo)
    public void restaurar(PedidoMemento memento) {
        this.estado = memento.getEstado();
        this.monto = memento.getMonto();
    }

    public void setEstado(String estado) { this.estado = estado; }
    public void setMonto(double monto) { this.monto = monto; }

    public String getDetalles() {
        return "Pedido [Estado: " + estado + " | Monto: $" + monto + "]";
    }
}