package app;
import java.time.LocalDate;

import DAO.ProductoMemoriaDAO;
import entity.Producto;
import patron.proxy.ConsolaLogger;
import patron.proxy.ProductoServiceProxy;
import patron.proxy.ProductoValidatorBasico;
import service.IProductoService;
import service.impl.ProductoServiceImpl;
import repository.IRepositorioProducto;

public class MainProxy {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 System.out.println("=== PRUEBA DIRECTA DEL PROXY ===");
			        // 1. Repositorio base (en memoria)
	        IRepositorioProducto repositorio = new ProductoMemoriaDAO();

	        // 2. Servicio real
	        IProductoService servicioReal = new ProductoServiceImpl(repositorio);

	        // 3. Crear Proxy envolviendo al servicio real
	        IProductoService servicioConProxy = new ProductoServiceProxy(
	            servicioReal,
	            new ProductoValidatorBasico(),
	            new ConsolaLogger()
	        );

	        // 4. Crear productos usando el Builder ✅
	        Producto p1 = new Producto.Builder()
	                .codigo("P001")
	                .nombre("Laptop Lenovo")
	                .precioVenta(3500)
	                .fechaImportacion(LocalDate.now())
	                .stock(10)
	                .build();

	        Producto p2 = new Producto.Builder()
	                .codigo("P002")
	                .nombre("")  // inválido
	                .precioVenta(0)
	                .fechaImportacion(LocalDate.now())
	                .stock(5)
	                .build();

	        System.out.println("\n--- Intentando registrar producto válido ---");
	        servicioConProxy.registrarProducto(p1);

	        System.out.println("\n--- Intentando registrar producto inválido ---");
	        servicioConProxy.registrarProducto(p2);

	        System.out.println("\n--- Listado final ---");
	        servicioConProxy.listarProductos().forEach(System.out::println);	     
	}

}
