package service.impl;

import java.util.List;

import entity.Producto;
import entity.Venta;
import patron.singleton.ConfiguracionGlobal;
import repository.IRepositorioVenta;
import service.ICurrencyConverter;
import service.IProductoService;
import service.IVentaService;


public class VentaServiceImpl implements IVentaService{
	private final IRepositorioVenta repoVenta;
    private final IProductoService productoService;
    private final ICurrencyConverter currencyConverter;

    public VentaServiceImpl(IRepositorioVenta repoVenta, 
                            IProductoService productoService, 
                            ICurrencyConverter currencyConverter) {
        this.repoVenta = repoVenta;
        this.productoService = productoService;
        this.currencyConverter = currencyConverter;
    }

    @Override
    public void registrarVenta(Venta venta) {
        Producto p = productoService.obtenerPorCodigo(venta.getProducto().getCodigo());
        if (p.getStock() < venta.getCantidad()) {
            throw new IllegalArgumentException("Stock insuficiente");
        }

        // Descuento de stock
        productoService.actualizarStock(p.getCodigo(), p.getStock() - venta.getCantidad());

        // Conversión de moneda al corporativo
        double precioCorporativo = currencyConverter.convertir(
            venta.getPrecioUnitario(),
            venta.getMonedaLocal(),
            ConfiguracionGlobal.obtenerInstancia().getMonedaCorporativa()
        );

        venta.setPrecioUnitario(precioCorporativo);
        repoVenta.guardar(venta);
    }

    @Override
    public List<Venta> listarVentas() {
        return repoVenta.listar();
    }

	
}
