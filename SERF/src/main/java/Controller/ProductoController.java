package Controller;

import service.IProductoService;
import java.util.List;

import entity.Producto;

public class ProductoController {
	 private final IProductoService servicioProducto;

	    public ProductoController(IProductoService servicioProducto) {
	        this.servicioProducto = servicioProducto;
	    }

	    public void registrarProducto(Producto producto) {
	        servicioProducto.registrarProducto(producto);
	        System.out.println("Producto registrado: " + producto.getNombre());
	    }

	    // Devuelve la lista para uso programático
	    public List<Producto> obtenerProductos() {
	        return servicioProducto.listarProductos();
	    }

	    // Método que imprime en consola (responsabilidad de presentación)
	    public void listarProductos() {
	        List<Producto> productos = servicioProducto.listarProductos();
	        System.out.println("\n Lista de productos (controller):");
	        productos.forEach(System.out::println);
	    }

	    public void actualizarStock(String codigo, int nuevoStock) {
	        servicioProducto.actualizarStock(codigo, nuevoStock);
	        System.out.println("Stock actualizado para producto " + codigo);
	    }

	    public Producto obtenerProducto(String codigo) {
	        return servicioProducto.obtenerPorCodigo(codigo);
	    }
}
