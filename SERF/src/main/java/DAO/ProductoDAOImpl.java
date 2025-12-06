package DAO;

import java.util.ArrayList;
import java.util.List;

import dominio.IProductoDAO;
import entity.Producto;

public class ProductoDAOImpl implements IProductoDAO {
	private final List<Producto> productos = new ArrayList<>();
	@Override
	public void guardar(Producto producto) {
		// TODO Auto-generated method stub
		   productos.add(producto);
	        System.out.println("Producto guardado: " + producto.getNombre());
	}

	@Override
	public Producto buscarPorCodigo(String codigo) {
		// TODO Auto-generated method stub
		return productos.stream()
                .filter(p -> p.getCodigo().equals(codigo))
                .findFirst()
                .orElse(null);
	}

	@Override
	public List<Producto> listar() {
		// TODO Auto-generated method stub
		return productos;
	}

	@Override
	public void actualizarStock(String codigo, int nuevoStock) {
		// TODO Auto-generated method stub
		  Producto p = buscarPorCodigo(codigo);
	        if (p != null) {
	            p.setStock(nuevoStock);
	            System.out.println("Stock actualizado: " + codigo + " -> " + nuevoStock);
	        } else {
	            System.out.println("Producto no encontrado.");
	        }
	    }
}

