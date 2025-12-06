package patron.bridge;

public class ReporteMensual extends Reporte {
	 public ReporteMensual(IFormatoReporte formato) {
	        super(formato);
	    }

	    @Override
	    public void generar(String titulo, String contenido) {
	        // Reasignamos el contenido propio del reporte mensual
	    	 titulo = "Reporte Financiero Mensual";
	    	    contenido =
	    	        "- Total Ventas: 120,000 EUR\n" +
	    	        "- Total Gastos: 45,000 EUR\n" +
	    	        "- Beneficio Neto: 75,000 EUR";

	    	    formato.generar(titulo, contenido);

	        // Usamos el puente (Bridge) para delegar al formato
	        formato.generar(titulo, contenido);
	    }
}
