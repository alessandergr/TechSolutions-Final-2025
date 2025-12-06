package app;

import patron.singleton.ConfiguracionGlobal;

public class MainSingleton {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 System.out.println("=== DEMO SINGLETON ===");

	        ConfiguracionGlobal cfg1 = ConfiguracionGlobal.obtenerInstancia();
	        ConfiguracionGlobal cfg2 = ConfiguracionGlobal.obtenerInstancia();

	        cfg1.setMonedaCorporativa("USD");

	        System.out.println("Configuración 1 moneda: " + cfg1.getMonedaCorporativa());
	        System.out.println("Configuración 2 moneda: " + cfg2.getMonedaCorporativa());

	        System.out.println("¿Son la misma instancia? " + (cfg1 == cfg2));
	    }
}

