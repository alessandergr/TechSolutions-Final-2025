package patron.composite;

import entity.Producto;

public class ProductoSimple implements IProductoComponent {

	private final Producto producto;

    public ProductoSimple(Producto producto) {
        this.producto = producto;
    }

    @Override
    public String getNombre() {
        return producto.getNombre();
    }

    @Override
    public double getPrecio() {
        return producto.getPrecio();
    }

    @Override
    public void mostrar() {
        System.out.println("- " + producto.getNombre() + " ($ " + producto.getPrecio() + ")");
    }

	@Override
	public Integer getStock() {
		// TODO Auto-generated method stub
		return null;
	}

}
