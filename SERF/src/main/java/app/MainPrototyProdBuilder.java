package app;

import java.time.LocalDate;

import entity.CategoriaProducto;
import entity.Producto;

public class MainPrototyProdBuilder {
	public static void main(String[] args) {
		Producto base = new Producto.Builder()
                .codigo("SPH100")
                .nombre("Smartphone X")
                .descripcion("Smartphone de gama alta")
                .categoria(new CategoriaProducto(1, "Smartphone"))
                .costoImportacion(700)
                .precioVenta(1200)
                .proveedor("Shenzhen Tech")
                .fechaImportacion(LocalDate.now())
                .stock(0)
                .build();

        System.out.println("Producto base: " + base);

        // Clonamos usando Prototype
        Producto azul = base.clone();
        azul.setNombre("Smartphone cambie de X a XX - Azulllll");
        azul.setStock(50);

        Producto rojo = base.clone();
        rojo.setNombre("Smartphone cambie de X a XXXxxxxx - Rojoooooo");
        rojo.setStock(30);

        // Mostramos resultados
        System.out.println("\nClones:");
        System.out.println(azul);
        System.out.println(rojo);

        System.out.println("\nProducto base sigue igual:");
        System.out.println(base);
        //System.out.println("Base hash: Objeto en memoria" + System.identityHashCode(base));
        //System.out.println("Azul hash: Objeto clonado en memoria" + System.identityHashCode(azul));
	    }
}

