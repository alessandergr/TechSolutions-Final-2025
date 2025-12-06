package patron.builder;

import dominio.IReporteBuilder;

public class ReporteDirector {
	  private IReporteBuilder builder;

	    public ReporteDirector(IReporteBuilder builder) {
	        this.builder = builder;
	    }

	    public void construirReporteGeneral() {
	        builder.construirEncabezado();
	        builder.construirCuerpo();
	        builder.construirPie();
	    }
}
