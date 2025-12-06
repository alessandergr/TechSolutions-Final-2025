package patron.stratey;

import entity.Producto;

public class PrecioNacionalStrategy implements EstrategiaPrecio {

	@Override
	public double calcularPrecioFinal(Producto producto) {
		// TODO Auto-generated method stub
		return producto.getPrecio() * 1.18; // IGV
	}
}
