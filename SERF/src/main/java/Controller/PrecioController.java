package Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import patron.stratey.IEstrategiaPrecio; // Importamos tu interfaz
import java.util.Map;

@RestController
@RequestMapping("/api/precios")
public class PrecioController {

    // Spring inyecta automáticamente tus estrategias ("estandar", "descuento") en este mapa
    @Autowired
    private Map<String, IEstrategiaPrecio> estrategias;

    @PostMapping("/calcular")
    public String calcularPrecio(@RequestParam String tipo, @RequestParam double precioBase) {

        // 1. Buscamos la estrategia según lo que pida el usuario (estandar o descuento)
        IEstrategiaPrecio estrategia = estrategias.get(tipo.toLowerCase());

        if (estrategia == null) {
            return "ERROR: La estrategia '" + tipo + "' no existe. Usa 'estandar' o 'descuento'.";
        }

        // 2. PATRÓN STRATEGY EN ACCIÓN:
        // El código no sabe cómo se calcula, solo le dice a la estrategia "calcula esto"
        double precioFinal = estrategia.calcularPrecio(precioBase);

        return "Precio Original: " + precioBase + " | Estrategia: " + tipo.toUpperCase() + " | Precio Final: " + precioFinal;
    }
}