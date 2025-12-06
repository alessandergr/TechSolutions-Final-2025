package patron.adapter;

import org.springframework.stereotype.Component;

// --- Simulación del servicio externo de Yape (No tocar) ---
class YapeService {
    public void yapear(String celular, double soles) {
        System.out.println("Yape API: Yapeando S/." + soles + " al " + celular);
    }
}
// ----------------------------------------------------------

@Component("yape")
public class YapeAdapter implements IPagoAdapter {

    private YapeService apiYape = new YapeService();

    @Override
    public boolean procesarPago(double monto) {
        // Adaptamos la llamada: Usamos un celular fijo de la tienda
        apiYape.yapear("999-123-456", monto);
        return true;
    }
}