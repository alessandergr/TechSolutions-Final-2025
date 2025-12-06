package patron.facade;

import java.util.List;
import Controller.ProductoController;
import DAO.ProductoMemoriaDAO;
import entity.Producto;
import patron.adapter.ProductoArchivoAdapter;
import patron.adapter.ProductoXMLAdapter;
import patron.adapter.ProductoXMLWriter;
import patron.composite.IProductoComponent;
import patron.composite.ProductoCompuesto;
import patron.composite.ProductoSimple;
import patron.factory.ProductoFactory;
import service.IProductoService;
import service.impl.ProductoServiceImpl;
import repository.IRepositorioProducto;

public class InventarioFacade {
	private final ProductoController controller;

    // 🔹 Constructor flexible: permite decidir si guardar en archivo o XML
    public InventarioFacade(boolean guardarEnArchivo, boolean guardarEnXML) {
        IRepositorioProducto repositorio = new ProductoMemoriaDAO();

        if (guardarEnArchivo)
            repositorio = new ProductoArchivoAdapter(repositorio);

        if (guardarEnXML) {
            ProductoXMLWriter writer = new ProductoXMLWriter("productos.xml");
            repositorio = new ProductoXMLAdapter(repositorio, writer);
        }

        IProductoService service = new ProductoServiceImpl(repositorio);
        this.controller = new ProductoController(service);
    }

    // 🔸 Métodos existentes: mantienen su comportamiento
    public void registrarProducto(String tipo, String codigo, String nombre) {
        Producto p = ProductoFactory.crearProducto(tipo, codigo, nombre);
        controller.registrarProducto(p);
    }

    public List<Producto> obtenerProductos() {
        return controller.obtenerProductos();
    }

    public void listarEnConsola() {
        controller.listarProductos();
    }

    public void actualizarStock(String codigo, int nuevoStock) {
        controller.actualizarStock(codigo, nuevoStock);
    }

    public Producto obtenerPorCodigo(String codigo) {
        return controller.obtenerProducto(codigo);
    }

    // 🔸 NUEVO: integración del patrón Composite (Combos de productos)
    public IProductoComponent crearCombo(String nombreCombo, List<Producto> productos) {
        ProductoCompuesto combo = new ProductoCompuesto(nombreCombo);
        for (Producto p : productos) {
            combo.agregar(new ProductoSimple(p));
        }
        return combo;
    }
}
