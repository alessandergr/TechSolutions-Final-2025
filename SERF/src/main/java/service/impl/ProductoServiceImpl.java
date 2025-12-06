package service.impl;

import java.util.List;

import entity.Producto;
import repository.IRepositorioProducto;
import service.IProductoService;

public class ProductoServiceImpl implements IProductoService {
	private final IRepositorioProducto repositorio;

    public ProductoServiceImpl(IRepositorioProducto repositorio) {
        this.repositorio = repositorio;
    }

    @Override
    public void registrarProducto(Producto producto) {
        repositorio.guardar(producto);
    }

    @Override
    public Producto obtenerPorCodigo(String codigo) {
        return repositorio.buscarPorCodigo(codigo);
    }

    @Override
    public List<Producto> listarProductos() {
        return repositorio.listar();
    }

    @Override
    public void actualizarStock(String codigo, int nuevoStock) {
    	Producto p = repositorio.buscarPorCodigo(codigo);
        if (p != null) {
            p.actualizarStockConEstado(nuevoStock);
            repositorio.actualizarStock(codigo, p.getStock());
        }
    }
}
