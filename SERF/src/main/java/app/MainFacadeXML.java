package app;

import entity.Producto;
import patron.facade.InventarioFacade;

public class MainFacadeXML {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		   // 🔹 Puedes activar o desactivar los adaptadores
        boolean guardarEnArchivo = true;
        boolean guardarEnXML = true;

        InventarioFacade inventario = new InventarioFacade(guardarEnArchivo, guardarEnXML);

        inventario.registrarProducto("tecnologia", "P001", "Laptop Dell");
        inventario.registrarProducto("tecnologia", "P002", "Mouse inalámbrico");

        inventario.actualizarStock("P001", 45);

        System.out.println("\nListado de productos:");
        inventario.listarEnConsola();

        Producto buscado = inventario.obtenerPorCodigo("P002");
        System.out.println("\nProducto encontrado: " + buscado);
	}

}
