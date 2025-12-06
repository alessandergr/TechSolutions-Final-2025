package patron.proxy;

import entity.Producto;

public interface IProductoValidator {
	 boolean esValido(Producto producto);
	 boolean stockValido(int nuevoStock);
}
