package patron.composite;

public class ServicioInventarioComposite {
	// Este método aplica el principio DIP: 
    // depende de la abstracción IProductoComponent, no de clases concretas.
    public void mostrarInventario(IProductoComponent componente) {
        System.out.println("\n=== INVENTARIO ===");
        componente.mostrar();
    }
}
