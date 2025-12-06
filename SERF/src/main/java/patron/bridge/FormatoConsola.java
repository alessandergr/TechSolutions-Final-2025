package patron.bridge;

public class FormatoConsola implements IFormatoReporte {
	 @Override
	    public void generar(String titulo, String contenido) {
	        System.out.println("=====================================");
	        System.out.println("" + titulo.toUpperCase());
	        System.out.println("=====================================");
	        System.out.println(contenido);
	        System.out.println("=====================================");
	    }
}
