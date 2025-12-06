package patron.observer;

import org.springframework.stereotype.Component;
import java.util.ArrayList;
import java.util.List;

@Component
public class ProductoStockSujeto {

    private List<IObservador> observadores = new ArrayList<>();
    private int stockActual = 100;
    private int stockMinimo = 10; // RF6: Nivel mínimo configurable

    // Método para agregar interesados (Gerente, Compras)
    public void agregarObservador(IObservador observador) {
        observadores.add(observador);
    }

    // Método que cambia el stock y dispara la alerta si es necesario
    public String venderProducto(int cantidad) {
        this.stockActual -= cantidad;

        if (this.stockActual < this.stockMinimo) {
            notificarObservadores();
            return "Venta realizada. ¡OJO! El stock bajó a " + stockActual + ". Se enviaron alertas.";
        }

        return "Venta realizada. Stock restante: " + stockActual;
    }

    private void notificarObservadores() {
        for (IObservador obs : observadores) {
            obs.actualizar("¡URGENTE! El producto 'Laptop Gamer' tiene stock bajo (" + stockActual + " unidades). Reponer de inmediato.");
        }
    }
}