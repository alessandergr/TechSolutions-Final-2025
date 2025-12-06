package Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import patron.adapter.IPagoAdapter;
import java.util.Map;

@RestController
@RequestMapping("/api/pagos") // Esta será la URL de acceso
public class PagoController {

    // Spring es inteligente: Busca todas las clases que implementen IPagoAdapter
    // y las mete en este mapa. La clave es el nombre ("paypal", "yape").
    @Autowired
    private Map<String, IPagoAdapter> pasarelas;

    @PostMapping("/procesar")
    public String realizarPago(@RequestParam String medio, @RequestParam double monto) {

        // 1. Buscamos el adaptador correcto (paypal o yape)
        IPagoAdapter adaptador = pasarelas.get(medio.toLowerCase());

        // 2. Validación simple
        if (adaptador == null) {
            return "ERROR: El medio de pago '" + medio + "' no existe o no está configurado.";
        }

        // 3. ¡Usamos el patrón Adapter!
        adaptador.procesarPago(monto);

        return "ÉXITO: Pago de " + monto + " procesado correctamente vía " + medio.toUpperCase();
    }
}