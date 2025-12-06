package patron.composite;

import java.util.ArrayList;
import java.util.List;

public class ProductoCompuesto implements IProductoComponent {
	private final String nombre;
    private final List<IProductoComponent> componentes = new ArrayList<>();

    public ProductoCompuesto(String nombre) {
        this.nombre = nombre;
    }

    @Override
    public String getNombre() {
        return nombre;
    }

    @Override
    public double getPrecio() {
        return componentes.stream().mapToDouble(IProductoComponent::getPrecio).sum();
    }

    @Override
    public void mostrar() {
        System.out.println("+ " + nombre + " (Total: $ " + getPrecio() + ")");
        for (IProductoComponent c : componentes) {
            c.mostrar();
        }
    }

    @Override
    public void agregar(IProductoComponent componente) {
        componentes.add(componente);
    }

    @Override
    public void eliminar(IProductoComponent componente) {
        componentes.remove(componente);
    }

    @Override
    public List<IProductoComponent> getComponentes() {
        return componentes;
    }

	@Override
	public Integer getStock() {
		// TODO Auto-generated method stub
		return null;
	}
}
