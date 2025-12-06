package patron.proxy;

import entity.Producto;

public class ProductoValidatorBasico implements IProductoValidator {

	@Override
	public boolean esValido(Producto producto) {
		// TODO Auto-generated method stub
		return producto != null &&
	               producto.getNombre() != null &&
	               !producto.getNombre().isEmpty() &&
	               producto.getPrecio() > 0;
	}

	@Override
	public boolean stockValido(int nuevoStock) {
		// TODO Auto-generated method stub
		  return nuevoStock >= 0;
	}

}
