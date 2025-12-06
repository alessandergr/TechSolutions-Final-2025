package patron.adapter;

import java.io.FileWriter;
import java.io.IOException;

import entity.Producto;

public class ProductoXMLWriter {

    private final String rutaArchivoXML;

    public ProductoXMLWriter(String rutaArchivoXML) {
        this.rutaArchivoXML = rutaArchivoXML;
    }

    public void escribirProducto(Producto p) {
        try (FileWriter fw = new FileWriter(rutaArchivoXML, true)) {
            String xml = convertirProductoAXML(p);
            fw.write(xml + System.lineSeparator());
        } catch (IOException e) {
            System.err.println("[XMLWriter] Error al escribir producto XML: " + e.getMessage());
        }
    }

    public void registrarActualizacionStock(String codigo, int nuevoStock) {
        try (FileWriter fw = new FileWriter(rutaArchivoXML, true)) {
            String xml = String.format(
                "<ActualizacionStock>\n" +
                "   <Codigo>%s</Codigo>\n" +
                "   <NuevoStock>%d</NuevoStock>\n" +
                "</ActualizacionStock>\n",
                codigo, nuevoStock
            );
            fw.write(xml);
        } catch (IOException e) {
            System.err.println("[XMLWriter] Error al escribir actualización de stock: " + e.getMessage());
        }
    }

    private String convertirProductoAXML(Producto p) {
        return String.format(
            "<Producto>\n" +
            "   <Codigo>%s</Codigo>\n" +
            "   <Nombre>%s</Nombre>\n" +
            "   <Stock>%d</Stock>\n" +
            "</Producto>",
            p.getCodigo(),
            p.getNombre(),
            p.getStock()
        );
    }
}
