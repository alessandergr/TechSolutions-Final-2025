package patron.state;
import entity.Producto;
public interface EstadoProducto {
	void manejarActualizacionStock(Producto producto, int nuevoStock);
    String getNombreEstado();
}
