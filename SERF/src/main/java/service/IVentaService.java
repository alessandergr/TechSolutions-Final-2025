package service;

import java.util.List;
import entity.Venta;
public interface IVentaService {

    void registrarVenta(Venta venta);

  
    List<Venta> listarVentas();
}
