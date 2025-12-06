package app;

import patron.builder.ReporteConsolaBuilder;
import patron.builder.ReporteDirector;
import dominio.IReporteBuilder;
public class MainBuilder {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		  System.out.println("=== DEMO BUILDER ===");

	        IReporteBuilder builder = new ReporteConsolaBuilder();
	        ReporteDirector director = new ReporteDirector(builder);

	        director.construirReporteGeneral();

	        String reporte = builder.obtenerResultado();
	        System.out.println(reporte);
	    }
 }



