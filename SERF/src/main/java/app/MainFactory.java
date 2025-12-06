package app;

import entity.Producto;
import patron.factory.ProductoFactory;

public class MainFactory {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		  System.out.println("=== DEMO FACTORY METHOD ===");

	        Producto p1 = ProductoFactory.crearProducto("Smartphone", "SP001", "iPhone 15 Pro");
	        Producto p2 = ProductoFactory.crearProducto("Laptop", "LP001", "Dell XPS 15");

	        System.out.println("Producto 1: " + p1);
	        System.out.println("Producto 2: " + p2);
	    }
}


