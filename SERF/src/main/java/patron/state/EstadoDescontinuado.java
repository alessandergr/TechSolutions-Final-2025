package patron.state;

import entity.Producto;

public class EstadoDescontinuado implements EstadoProducto {

	@Override
	public void manejarActualizacionStock(Producto producto, int nuevoStock) {
		System.out.println(" Producto descontinuado. No se puede actualizar stock.");
		
	}

	@Override
	public String getNombreEstado() {
		// TODO Auto-generated method stub
		 return "Descontinuado";
	}

}
