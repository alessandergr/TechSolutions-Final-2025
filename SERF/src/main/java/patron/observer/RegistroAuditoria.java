package patron.observer;

public class RegistroAuditoria implements ObservadorProducto {
	@Override
	public void notificarCambio(String mensaje) {
		// TODO Auto-generated method stub
		System.out.println("[AUDITORÍA] " + mensaje);
	}
}
