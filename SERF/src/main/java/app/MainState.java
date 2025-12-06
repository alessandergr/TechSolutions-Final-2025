package app;
import entity.CategoriaProducto;
import entity.Producto;
import patron.observer.AlertaInventario;
import patron.observer.RegistroAuditoria;
import patron.state.EstadoDescontinuado;
public class MainState {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		// Crear un producto con estado inicial (Disponible)
        Producto producto = new Producto.Builder()
                .codigo("P001")
                .descripcion("Laptop Gamer")
                .stock(10)
                .precio(4500.00)
                .categoria(new CategoriaProducto(1, "Smartphone"))
                .build();

        // Registrar observadores (Opcional para las pruebas, pero útil)
        producto.agregarObservador(new RegistroAuditoria());
        producto.agregarObservador(new AlertaInventario());

        // === PRUEBAS DEL PATRÓN STATE ===

        System.out.println("Estado inicial: " + producto.getEstado().getNombreEstado());

        // 1. Actualizar stock normal
        producto.actualizarStockConEstado(0);  
        System.out.println("---------------------");

        // 2. Llevar el stock a cero → cambia automáticamente a EstadoSinStock
        producto.actualizarStockConEstado(5);
        System.out.println("---------------------");

        // 3. Recuperar stock → regresa automáticamente a EstadoDisponible
        producto.actualizarStockConEstado(0);
        System.out.println("---------------------");
        // 4. Pasar a estado Descontinuado manualmente
        producto.setEstado(new EstadoDescontinuado());
        System.out.println("---------------------");
        // 5. Intentar cambiar stock estando descontinuado
        producto.actualizarStockConEstado(6);
	}
}
