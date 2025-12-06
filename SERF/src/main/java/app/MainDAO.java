package app;
import DAO.ProductoMemoriaDAO;
import entity.Producto;
import patron.factory.ProductoFactory;
import repository.IRepositorioProducto;

public class MainDAO {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("=== DEMO DAO ===");
        IRepositorioProducto dao = new ProductoMemoriaDAO();        
        Producto p1 = ProductoFactory.crearProducto("Accesorio", "AC001", "Mouse inalámbrico");
        dao.guardar(p1);
        System.out.println("Producto guardado: " + dao.buscarPorCodigo("AC001"));
        System.out.println("Listado completo:");
        dao.listar().forEach(System.out::println);
	}
}
