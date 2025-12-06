package patron.singleton;

public class ConfiguracionGlobal {
	  private static volatile ConfiguracionGlobal instancia;
	    private String monedaCorporativa = "EUR";
	    private String formatoFecha = "yyyy-MM-dd";

	    private ConfiguracionGlobal() { }

	    public static ConfiguracionGlobal obtenerInstancia() {
	        if (instancia == null) {
	            synchronized (ConfiguracionGlobal.class) {
	                if (instancia == null) instancia = new ConfiguracionGlobal();
	            }
	        }
	        return instancia;
	    }

	    public String getMonedaCorporativa() { return monedaCorporativa; }
	    public void setMonedaCorporativa(String moneda) { this.monedaCorporativa = moneda; }
	    public String getFormatoFecha() { return formatoFecha; }
	    public void setFormatoFecha(String formato) { this.formatoFecha = formato; }
}
