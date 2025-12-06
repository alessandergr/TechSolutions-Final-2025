package app;

import Controller.ProductoController;
import DAO.ProductoMemoriaDAO;
import entity.Producto;
import patron.factory.ProductoFactory;
import service.impl.ProductoServiceImpl;

public class MainServiceController {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("=== DEMO SERVICE + CONTROLLER ===");

        ProductoMemoriaDAO dao = new ProductoMemoriaDAO();
        ProductoServiceImpl service = new ProductoServiceImpl(dao);
        ProductoController controller = new ProductoController(service);

        Producto p1 = ProductoFactory.crearProducto("Smartphone", "SP001", "Huawei P70");
        controller.registrarProducto(p1);

        controller.listarProductos();
    }
}

