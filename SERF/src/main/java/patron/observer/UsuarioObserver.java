package patron.observer;

public class UsuarioObserver implements IObservador {
    private String nombre;

    public UsuarioObserver(String nombre) {
        this.nombre = nombre;
    }

    @Override
    public void actualizar(String mensaje) {
        // Aquí simulamos que le llega un correo o alerta al celular
        System.out.println("ALERTA PARA " + nombre.toUpperCase() + ": " + mensaje);
    }
}