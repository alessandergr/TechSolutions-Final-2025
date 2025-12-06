package app;

import entity.Producto;
import patron.factory.ProductoFactory;
import patron.composite.IProductoComponent;
import patron.composite.ProductoSimple;
import patron.composite.ServicioInventarioComposite;
import patron.composite.ProductoCompuesto;

public class MainComposite {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        System.out.println("=== DEMO PATRÓN COMPOSITE (INVENTARIO) ===");
  
        // Crear Productos usando la fábrica existente (no new Producto)
        Producto p1 = ProductoFactory.crearProducto("laptop", "P001", "Laptop Lenovo");
        Producto p2 = ProductoFactory.crearProducto("accesorio", "P002", "Mouse Logitech");
        Producto p3 = ProductoFactory.crearProducto("accesorio", "P003", "Teclado Mecánico");

        // Adaptadores simples
        IProductoComponent laptop = new ProductoSimple(p1);
        IProductoComponent mouse  = new ProductoSimple(p2);
        IProductoComponent teclado = new ProductoSimple(p3);

        // Composición
        ProductoCompuesto comboPerifericos = new ProductoCompuesto("Combo Periféricos");
        comboPerifericos.agregar(mouse);
        comboPerifericos.agregar(teclado);

        ProductoCompuesto comboOficina = new ProductoCompuesto("Combo Oficina");
        comboOficina.agregar(laptop);
        comboOficina.agregar(comboPerifericos);

        // Mostrar inventario
        ServicioInventarioComposite servicio = new ServicioInventarioComposite();
        servicio.mostrarInventario(comboOficina);
	}

}
