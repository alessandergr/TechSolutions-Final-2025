package patron.builder;

import java.time.LocalDateTime;

import dominio.IReporteBuilder;

public class ReporteConsolaBuilder implements IReporteBuilder {
	 private StringBuilder reporte;

	    // Constructor
	    public ReporteConsolaBuilder() {
	        this.reporte = new StringBuilder();
	    }

	    @Override
	    public void construirEncabezado() {
	        reporte.append("========================================\n");
	        reporte.append("       REPORTE DE INVENTARIO SERF     \n");
	        reporte.append("========================================\n");
	        reporte.append("Generado: ").append(LocalDateTime.now()).append("\n\n");
	    }

	    @Override
	    public void construirCuerpo() {
	        reporte.append("Contenido del reporte:\n");
	        reporte.append("- Productos registrados\n");
	        reporte.append("- Stock actualizado\n");
	        reporte.append("- Valor total estimado\n\n");
	    }

	    @Override
	    public void construirPie() {
	        reporte.append("========================================\n");
	        reporte.append("Fin del Reporte SERF\n");
	        reporte.append("========================================\n");
	    }

	    @Override
	    public String obtenerResultado() {
	        return reporte.toString();
	    }
}
