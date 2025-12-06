package patron.stratey;

import org.springframework.stereotype.Component;

@Component("estandar")
public class PrecioEstandar implements IEstrategiaPrecio {
    @Override
    public double calcularPrecio(double precioBase) {
        return precioBase; // Cobra el precio tal cual
    }
}