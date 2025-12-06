package app;
import patron.bridge.FormatoConsola;
import patron.bridge.FormatoHTML;
import patron.bridge.IFormatoReporte;
import patron.bridge.ReporteAnual;
import patron.bridge.ReporteMensual;
import patron.bridge.Reporte;
public class MainBridge {

	public static void main(String[] args) {
		 System.out.println("=== DEMO PATRÓN BRIDGE INTEGRADO ===");

		// 1️⃣ Creamos los distintos formatos de salida (Implementors del Bridge)
	        IFormatoReporte formatoConsola = new FormatoConsola();
	        IFormatoReporte formatoHTML = new FormatoHTML();

	        // 2️⃣ Creamos los reportes (Abstraction + RefinedAbstraction)
	        Reporte reporteMensualConsola = new ReporteMensual(formatoConsola);
	        Reporte reporteMensualHTML = new ReporteMensual(formatoHTML);

	        Reporte reporteAnualConsola = new ReporteAnual(formatoConsola);
	        Reporte reporteAnualHTML = new ReporteAnual(formatoHTML);

	        // 3️⃣ Generamos reportes en ambos formatos
	        System.out.println("\n========= Reporte MENSUAL - Consola =========");
	        reporteMensualConsola.generar("", "");

	        System.out.println("\n=========Reporte MENSUAL - HTML =========");
	        reporteMensualHTML.generar("", "");

	        System.out.println("\n========= Reporte ANUAL - Consola =========");
	        reporteAnualConsola.generar("", "");

	        System.out.println("\n========= Reporte ANUAL - HTML =========");
	        reporteAnualHTML.generar("", "");
	    }	
}

