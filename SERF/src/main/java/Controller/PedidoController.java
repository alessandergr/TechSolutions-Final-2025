package Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import patron.command.*;

import java.util.Stack;

@RestController
@RequestMapping("/api/pedidos")
public class PedidoController {

    @Autowired
    private Pedido pedidoActual; // Usamos un solo pedido de ejemplo

    // Pila para guardar el historial de comandos (para poder hacer Undo varias veces)
    private Stack<ICommand> historial = new Stack<>();

    @PostMapping("/estado")
    public String cambiarEstado(@RequestParam String nuevoEstado) {
        // 1. Creamos el comando
        ICommand comando = new CambiarEstadoCommand(pedidoActual, nuevoEstado);

        // 2. Lo ejecutamos
        comando.ejecutar();

        // 3. Lo guardamos en el historial
        historial.push(comando);

        return "Comando ejecutado. " + pedidoActual.getDetalles();
    }

    @PostMapping("/deshacer")
    public String deshacerUltimoCambio() {
        if (!historial.isEmpty()) {
            // Sacamos el último comando y le decimos "deshazte"
            ICommand ultimoComando = historial.pop();
            ultimoComando.deshacer();
            return "¡DESHACER EXITOSO! Se volvió atrás. " + pedidoActual.getDetalles();
        }
        return "Nada que deshacer. " + pedidoActual.getDetalles();
    }
}