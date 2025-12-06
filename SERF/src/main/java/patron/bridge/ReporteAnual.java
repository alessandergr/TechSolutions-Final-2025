package patron.bridge;

public class ReporteAnual extends Reporte{
	 public ReporteAnual(IFormatoReporte formato) {
	        super(formato);
	    }

	    @Override
	    public void generar(String titulo, String contenido) {
	        // ✅ No redeclaramos variables: solo reasignamos
	        titulo = "Reporte Financiero Anual";
	        contenido =
	            "- Ventas totales: 1,450,000 EUR\n" +
	            "- Gastos totales: 830,000 EUR\n" +
	            "- Beneficio neto anual: 620,000 EUR";

	        formato.generar(titulo, contenido);
	    }
	}
