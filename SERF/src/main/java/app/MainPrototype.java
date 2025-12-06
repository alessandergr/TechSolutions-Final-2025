package app;

import patron.prototype.ProductoPrototype;
public class MainPrototype {

	public static void main(String[] args) {
		
        ProductoPrototype base = new ProductoPrototype("SPH100", "Smartphone X", 1200, 0);
        System.out.println("Producto base (original): " + base);
        
        ProductoPrototype azul = base.clone();
        azul.setNombre("Smartphone X - Azul");
        azul.setStock(50);

        ProductoPrototype rojo = base.clone();
        rojo.setNombre("Smartphone X - Rojo");
        rojo.setStock(30);

       
        System.out.println("\nClones:");
        System.out.println(azul);
        System.out.println(rojo);

        
        System.out.println("\nProducto base sigue igual:");
        System.out.println(base);
	}
}
