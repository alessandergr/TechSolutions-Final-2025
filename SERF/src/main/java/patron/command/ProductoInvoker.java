package patron.command;

public class ProductoInvoker {
	public void ejecutarOperacion(ICommand command) {
        command.ejecutar();
    }
}
