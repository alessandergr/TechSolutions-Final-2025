package patron.proxy;

import org.springframework.stereotype.Component;

// Este es el objeto REAL que queremos proteger
@Component("reporteReal")
public class ReporteFinancieroReal implements IReporteService {

    @Override
    public String leerReporte() {
        return "DATOS CONFIDENCIALES: Ganancias 2025: $1,000,000 | Pérdidas: $0";
    }
}