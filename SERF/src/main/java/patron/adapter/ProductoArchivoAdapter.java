package patron.adapter;

import java.io.FileWriter;
import java.io.IOException;
import java.util.List;

import entity.Producto;
import repository.IRepositorioProducto;

public class ProductoArchivoAdapter implements IRepositorioProducto {
	private final IRepositorioProducto daoInterno;
    private final String rutaArchivo;

    public ProductoArchivoAdapter(IRepositorioProducto daoInterno) {
        this(daoInterno, "productos.txt");
    }

    public ProductoArchivoAdapter(IRepositorioProducto daoInterno, String rutaArchivo) {
        this.daoInterno = daoInterno;
        this.rutaArchivo = rutaArchivo;
    }

    @Override
    public void guardar(Producto producto) {
        daoInterno.guardar(producto);
        try (FileWriter fw = new FileWriter(rutaArchivo, true)) {
            fw.write(producto.toString() + System.lineSeparator());
        } catch (IOException e) {
            System.err.println("[ArchivoAdapter] Error al escribir archivo: " + e.getMessage());
        }
    }

    @Override
    public Producto buscarPorCodigo(String codigo) {
        return daoInterno.buscarPorCodigo(codigo);
    }

    @Override
    public List<Producto> listar() {
        return daoInterno.listar();
    }

    @Override
    public void actualizarStock(String codigo, int nuevoStock) {
        daoInterno.actualizarStock(codigo, nuevoStock);
        try (FileWriter fw = new FileWriter(rutaArchivo, true)) {
            fw.write(String.format("ACTUALIZAR_STOCK|%s|%d%n", codigo, nuevoStock));
        } catch (IOException e) {
            System.err.println("[ArchivoAdapter] Error al escribir archivo: " + e.getMessage());
        }
    }
}
