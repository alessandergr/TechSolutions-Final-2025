package patron.adapter;

import java.util.List;

import entity.Producto;
import repository.IRepositorioProducto;

public class ProductoXMLAdapter implements IRepositorioProducto {

    private final IRepositorioProducto repositorioBase;
    private final ProductoXMLWriter xmlWriter;

    public ProductoXMLAdapter(IRepositorioProducto repositorioBase, ProductoXMLWriter xmlWriter) {
        this.repositorioBase = repositorioBase;
        this.xmlWriter = xmlWriter;
    }

    @Override
    public void guardar(Producto producto) {
        repositorioBase.guardar(producto); // lógica original
        xmlWriter.escribirProducto(producto); // extensión
        System.out.println("[XMLAdapter] Guardado en repositorio + XML");
    }

    @Override
    public Producto buscarPorCodigo(String codigo) {
        return repositorioBase.buscarPorCodigo(codigo);
    }

    @Override
    public List<Producto> listar() {
        return repositorioBase.listar();
    }

    @Override
    public void actualizarStock(String codigo, int nuevoStock) {
        repositorioBase.actualizarStock(codigo, nuevoStock);
        xmlWriter.registrarActualizacionStock(codigo, nuevoStock);
        System.out.println("[XMLAdapter] Stock actualizado también en XML");
    }

}
