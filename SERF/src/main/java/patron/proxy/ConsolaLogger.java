package patron.proxy;

public class ConsolaLogger implements IProductoLogger {

	@Override
	public void registrar(String mensaje) {
		// TODO Auto-generated method stub
		 System.out.println("[Proxy-LOG] " + mensaje);
	}

}
