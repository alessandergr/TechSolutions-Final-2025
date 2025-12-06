package patron.stratey;
import entity.Producto;
public class PrecioPromocionStrategy implements EstrategiaPrecio{

	@Override
	public double calcularPrecioFinal(Producto producto) {
		// TODO Auto-generated method stub
		return producto.getPrecio() * 0.80; // 20% descuento
	}

}
