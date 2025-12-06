package patron.bridge;

public class ReporteFinanciero extends Reporte{
	public ReporteFinanciero(IFormatoReporte formato) {
        super(formato);
    }

    @Override
    public void generar(String titulo, String contenido) {
        formato.generar(titulo, contenido);
    }
}
