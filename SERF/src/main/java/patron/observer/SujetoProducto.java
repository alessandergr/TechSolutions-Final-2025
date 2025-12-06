package patron.observer;

public interface SujetoProducto {
	  void agregarObservador(ObservadorProducto observador);
	  void eliminarObservador(ObservadorProducto observador);
	  void notificarObservadores(String mensaje);
}
