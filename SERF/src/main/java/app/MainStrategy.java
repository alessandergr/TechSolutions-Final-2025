package app;

import entity.CategoriaProducto;
import entity.Producto;
import patron.stratey.PrecioImportadoStrategy;
import patron.stratey.PrecioNacionalStrategy;
import patron.stratey.PrecioPromocionStrategy;


public class MainStrategy {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		  Producto p = new Producto.Builder()
	                .codigo("P001")
	                .nombre("Laptop Gamer")
	                .precio(4000)
	                .costoImportacion(300)
	                .stock(10)
	                .build();

	        // === ESTRATEGIA 1: Producto Nacional ===
	        p.setEstrategiaPrecio(new PrecioNacionalStrategy());
	        System.out.println("Precio Nacional: " + p.obtenerPrecioFinal());

	        // === ESTRATEGIA 2: Producto Importado ===
	        p.setEstrategiaPrecio(new PrecioImportadoStrategy());
	        System.out.println("Precio Importado: " + p.obtenerPrecioFinal());

	        // === ESTRATEGIA 3: Producto en Promoción ===
	        p.setEstrategiaPrecio(new PrecioPromocionStrategy());
	        System.out.println("Precio Promoción: " + p.obtenerPrecioFinal());	
	}

}
