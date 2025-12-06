package dominio;

public interface IReporteBuilder {
	void construirEncabezado();
    void construirCuerpo();
    void construirPie();
    String obtenerResultado();
}
