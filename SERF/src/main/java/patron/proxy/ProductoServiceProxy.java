package patron.proxy;

import java.util.List;

import entity.Producto;
import service.IProductoService;

public class ProductoServiceProxy implements IProductoService{
    private final IProductoService servicioReal;
    private final IProductoValidator validador;
    private final IProductoLogger logger;
    
    public ProductoServiceProxy(IProductoService servicioReal, 
            IProductoValidator validador, 
            IProductoLogger logger) {
    		this.servicioReal = servicioReal;
    		this.validador = validador;
    		this.logger = logger;
    		}

	@Override
	public void registrarProducto(Producto producto) {
		// TODO Auto-generated method stub
		  if (!validador.esValido(producto)) {
	            logger.registrar("❌ Producto inválido: " + producto);
	            return;
	        }
	        logger.registrar("Registrando producto: " + producto.getCodigo());
	        servicioReal.registrarProducto(producto);
	}

	@Override
	public Producto obtenerPorCodigo(String codigo) {
		// TODO Auto-generated method stub
		 logger.registrar("Buscando producto: " + codigo);
	        return servicioReal.obtenerPorCodigo(codigo);
	}

	@Override
	public List<Producto> listarProductos() {
		// TODO Auto-generated method stub
		 logger.registrar("Listando productos");
	        return servicioReal.listarProductos();
	}

	@Override
	public void actualizarStock(String codigo, int nuevoStock) {
		// TODO Auto-generated method stub
		if (!validador.stockValido(nuevoStock)) {
            logger.registrar("Stock inválido para " + codigo + ": " + nuevoStock);
            return;
        }
        logger.registrar("Actualizando stock de " + codigo);
        servicioReal.actualizarStock(codigo, nuevoStock);
    }
}

