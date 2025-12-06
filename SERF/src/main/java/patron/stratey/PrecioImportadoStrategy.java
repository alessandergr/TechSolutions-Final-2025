package patron.stratey;

import entity.Producto;

public class PrecioImportadoStrategy implements EstrategiaPrecio {

	@Override
	public double calcularPrecioFinal(Producto producto) {
		// TODO Auto-generated method stub
		return producto.getPrecio() + producto.getCostoImportacion() + 50; // + comisión
	}

}
