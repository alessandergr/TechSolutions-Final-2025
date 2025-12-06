package patron.bridge;

public abstract class Reporte {
	protected IFormatoReporte formato;

    protected Reporte(IFormatoReporte formato) {
        this.formato = formato;
    }

    public abstract void generar(String titulo, String contenido);
}
