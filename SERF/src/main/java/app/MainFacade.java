package app;

import java.util.List;

import entity.Producto;
import patron.facade.InventarioFacade;

public class MainFacade {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("===  DEMO FACADE ===");

		// Ahora el constructor tiene 2 parámetros
		InventarioFacade facade = new InventarioFacade(false, true);

		facade.registrarProducto("Smartphone", "SP001", "Samsung Galaxy S24");
		facade.registrarProducto("Laptop", "LP001", "Lenovo ThinkPad");

		facade.listarEnConsola();

		Producto buscado = facade.obtenerPorCodigo("SP001");
		System.out.println("\nProducto encontrado: " + buscado);

		facade.actualizarStock("SP001", 100);

		System.out.println("\nProductos desde método obtenerProductos():");
		List<Producto> lista = facade.obtenerProductos();
		lista.forEach(System.out::println);
	}

}
