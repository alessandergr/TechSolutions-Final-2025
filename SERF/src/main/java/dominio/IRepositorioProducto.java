package dominio;

import java.util.List;

import entity.Producto;

public interface IRepositorioProducto {
	 void guardar(Producto producto);
	    Producto buscarPorCodigo(String codigo);
	    List<Producto> listar();
	    void actualizarStock(String codigo, int nuevoStock);
}
