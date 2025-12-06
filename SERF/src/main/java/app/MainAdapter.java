package app;
import java.util.List;

import DAO.ProductoMemoriaDAO;
import entity.Producto;
import patron.factory.ProductoFactory;
import patron.adapter.ProductoArchivoAdapter;
import repository.IRepositorioProducto;

public class MainAdapter {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("=== ADAPTER ===");
        IRepositorioProducto repoMemoria = new ProductoMemoriaDAO();
        IRepositorioProducto repoArchivo = new ProductoArchivoAdapter(repoMemoria);
        Producto p1 = ProductoFactory.crearProducto("Smartphone", "SP001", "Xiaomi 14 Pro");
        repoArchivo.guardar(p1);        
        Producto p2 = ProductoFactory.crearProducto("Laptop", "LP001", "Asus ZenBook");
        repoArchivo.guardar(p2);
        System.out.println("\n Productos almacenados en memoria y archivo:");
        List<Producto> lista = repoArchivo.listar();
        lista.forEach(System.out::println);
	}
}
