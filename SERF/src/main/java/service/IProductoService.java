package service;

import java.util.List;

import entity.Producto;

public interface IProductoService {
	void registrarProducto(Producto producto);
    Producto obtenerPorCodigo(String codigo);
    List<Producto> listarProductos();
    void actualizarStock(String codigo, int nuevoStock);
}
