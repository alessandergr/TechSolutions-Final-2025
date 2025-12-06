package patron.state;
import entity.Producto;

public class EstadoDisponible implements EstadoProducto {

	@Override
	public void manejarActualizacionStock(Producto producto, int nuevoStock) {
		 producto.setStock(nuevoStock);
	        if (nuevoStock == 0) {
	            producto.setEstado(new EstadoSinStock());
	        }
	        System.out.println("Producto disponible. Stock actualizado a " + nuevoStock);
		
	}

	@Override
	public String getNombreEstado() {
		// TODO Auto-generated method stub
		 return "Disponible";
	}
}
