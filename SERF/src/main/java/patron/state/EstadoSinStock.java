package patron.state;
import entity.Producto;

public class EstadoSinStock implements EstadoProducto {
	@Override
	public void manejarActualizacionStock(Producto producto, int nuevoStock) {
		producto.setStock(nuevoStock);
        if (nuevoStock > 0) {
            producto.setEstado(new EstadoDisponible());
        }
        System.out.println(" Producto sin stock. En espera de reposición.");
	}
	@Override
	public String getNombreEstado() {
		// TODO Auto-generated method stub
		  return "Sin Stock";
	}
}
