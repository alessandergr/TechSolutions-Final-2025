package patron.command;

// Comando concreto: Cambia el estado del pedido pero recuerda el anterior
public class CambiarEstadoCommand implements ICommand {
    private Pedido pedido;
    private String nuevoEstado;
    private PedidoMemento backup; // Aquí guardamos la foto antes de cambiar

    public CambiarEstadoCommand(Pedido pedido, String nuevoEstado) {
        this.pedido = pedido;
        this.nuevoEstado = nuevoEstado;
    }

    @Override
    public void ejecutar() {
        // 1. Guardamos estado actual antes de tocar nada (Memento)
        this.backup = pedido.guardar();
        // 2. Aplicamos el cambio
        pedido.setEstado(nuevoEstado);
    }

    @Override
    public void deshacer() {
        if (this.backup != null) {
            // 3. Restauramos la foto guardada
            pedido.restaurar(this.backup);
        }
    }
}