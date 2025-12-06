package patron.adapter;

import org.springframework.stereotype.Component;

// --- Simulación del servicio externo de PayPal (No tocar) ---
class PayPalService {
    public void enviarDinero(double amount, String currency) {
        System.out.println("PayPal API: Enviando " + amount + " " + currency);
    }
}
// ------------------------------------------------------------

@Component("paypal") // Nombre para que Spring lo reconozca
public class PayPalAdapter implements IPagoAdapter {

    private PayPalService apiPayPal = new PayPalService();

    @Override
    public boolean procesarPago(double monto) {
        // AQUÍ ESTÁ EL PATRÓN:
        // Adaptamos "procesarPago" (nuestro) a "enviarDinero" (de ellos)
        apiPayPal.enviarDinero(monto, "USD");
        return true;
    }
}