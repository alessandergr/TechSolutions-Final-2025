package patron.proxy;

import org.springframework.stereotype.Component;

@Component("proxyReporte")
public class ProxyReporte implements IReporteService {

    private ReporteFinancieroReal reporteReal = new ReporteFinancieroReal();
    private String usuarioRol;

    // Método para simular el inicio de sesión del usuario
    public void setUsuarioRol(String rol) {
        this.usuarioRol = rol;
    }

    @Override
    public String leerReporte() {
        // VALIDACIÓN DE SEGURIDAD (RF4)
        if ("Gerente".equalsIgnoreCase(usuarioRol) || "Contador".equalsIgnoreCase(usuarioRol)) {
            // Si tiene permiso, llamamos al objeto real
            return "ACCESO CONCEDIDO: " + reporteReal.leerReporte();
        } else {
            // Si no, bloqueamos el acceso
            return "ACCESO DENEGADO: El rol '" + usuarioRol + "' no tiene permisos para ver reportes financieros.";
        }
    }
}
