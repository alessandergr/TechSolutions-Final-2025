package Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import patron.observer.ProductoStockSujeto;
import patron.observer.UsuarioObserver;

@RestController
@RequestMapping("/api/inventario")
public class InventarioController {

    @Autowired
    private ProductoStockSujeto productoSujeto;

    // Configuramos los observadores una sola vez al inicio
    public InventarioController(ProductoStockSujeto sujeto) {
        this.productoSujeto = sujeto;
        // RF5: Agregamos al Gerente y a Compras a la lista de avisos
        this.productoSujeto.agregarObservador(new UsuarioObserver("Gerente General"));
        this.productoSujeto.agregarObservador(new UsuarioObserver("Jefe de Compras"));
    }

    @PostMapping("/vender")
    public String vender(@RequestParam int cantidad) {
        // Simulamos la venta
        return productoSujeto.venderProducto(cantidad);
    }
}