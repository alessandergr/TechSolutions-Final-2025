package DAO;

import java.util.ArrayList;
import java.util.List;

import entity.Producto;
import repository.IRepositorioProducto;

public class ProductoMemoriaDAO implements IRepositorioProducto{
	 private final List<Producto> productos = new ArrayList<>();

	    @Override
	    public void guardar(Producto p) {
	        productos.add(p);
	        System.out.println("[DAO-MEM] Guardado en memoria: " + p.getCodigo());
	    }

	    @Override
	    public Producto buscarPorCodigo(String codigo) {
	        return productos.stream()
	                .filter(x -> x.getCodigo().equals(codigo))
	                .findFirst()
	                .orElse(null);
	    }

	    @Override
	    public List<Producto> listar() {
	        return new ArrayList<>(productos);
	    }

	    @Override
	    public void actualizarStock(String codigo, int nuevoStock) {
	        Producto p = buscarPorCodigo(codigo);
	        if (p != null) {
	            p.setStock(nuevoStock);
	            System.out.println("[DAO-MEM] Stock actualizado: " + codigo + " -> " + nuevoStock);
	        } else {
	            System.out.println("[DAO-MEM] Producto no encontrado: " + codigo);
	        }
	    }
}
