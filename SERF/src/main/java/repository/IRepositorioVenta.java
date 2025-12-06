package repository;

import java.util.List;

import entity.Venta;
public interface IRepositorioVenta {
	  void guardar(Venta venta);
	   List<Venta> listar();
	   Venta buscarPorNumeroFactura(String numeroFactura);
}
