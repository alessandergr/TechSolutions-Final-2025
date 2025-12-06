package patron.bridge;
import java.io.FileWriter;
import java.io.IOException;
public class FormatoHTML implements IFormatoReporte {

    @Override
    public void generar(String titulo, String contenido) {
    	String html =
    	        "<html>\n" +
    	        "<head><title>" + titulo + "</title></head>\n" +
    	        "<body>\n" +
    	        "    <h1>" + titulo + "</h1>\n" +
    	        "    <p>" + contenido + "</p>\n" +
    	        "</body>\n" +
    	        "</html>";

    	try (FileWriter fw = new FileWriter("reporte.html")) {
            fw.write(html);
            System.out.println("Reporte HTML generado correctamente (reporte.html)");
        } catch (IOException e) {
            System.err.println("Error al generar HTML: " + e.getMessage());
        }
    }
}
