package patron.observer;

public class AlertaInventario implements ObservadorProducto {

	@Override
	public void notificarCambio(String mensaje) {
		// TODO Auto-generated method stub
		System.out.println("[ALERTA INVENTARIO] " + mensaje);
	}

}
