package patron.stratey;

import org.springframework.stereotype.Component;

@Component("descuento")
public class PrecioDescuento implements IEstrategiaPrecio {
    @Override
    public double calcularPrecio(double precioBase) {
        return precioBase * 0.90; // Aplica 10% de descuento
    }
}