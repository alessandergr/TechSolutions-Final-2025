package Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import patron.proxy.ProxyReporte;

@RestController
@RequestMapping("/api/reportes")
public class ReporteController {

    @Autowired
    private ProxyReporte proxy;

    @GetMapping("/ver")
    public String verReporte(@RequestParam String rol) {
        // Le decimos al proxy quién es el usuario actual
        proxy.setUsuarioRol(rol);

        // Intentamos leer el reporte (el proxy decidirá si nos deja o no)
        return proxy.leerReporte();
    }
}