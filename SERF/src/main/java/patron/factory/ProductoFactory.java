package patron.factory;

import java.time.LocalDate;

import entity.CategoriaProducto;
import entity.Producto;

public class ProductoFactory {
	public static Producto crearProducto(String tipo, String codigo, String nombre) {
        CategoriaProducto categoria;
        double costo = 0, precio = 0;
        String proveedor = "Desconocido";

        switch (tipo == null ? "" : tipo.toUpperCase()) {
            case "SMARTPHONE":
                categoria = new CategoriaProducto(1, "Smartphone");
                costo = 700; precio = 1200; proveedor = "Proveedor Shenzhen";
                break;
            case "LAPTOP":
                categoria = new CategoriaProducto(2, "Laptop");
                costo = 900; precio = 1600; proveedor = "Proveedor Shenzhen";
                break;
            case "ACCESORIO":
                categoria = new CategoriaProducto(3, "Accesorio");
                costo = 20; precio = 45; proveedor = "Proveedor Accesorios";
                break;
            default:
                categoria = new CategoriaProducto(99, "Otro");
                costo = 100; precio = 200;
                break;
        }

        return new Producto.Builder()
                .codigo(codigo)
                .nombre(nombre)
                .descripcion("Creado por ProductoFactory")
                .categoria(categoria)
                .costoImportacion(costo)
                .precioVenta(precio)
                .proveedor(proveedor)
                .fechaImportacion(LocalDate.now())
                .stock(100)
                .precio(precio)
                .build();
    }
}
