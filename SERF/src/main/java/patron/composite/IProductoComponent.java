package patron.composite;

import java.util.List;
public interface IProductoComponent {
	String getNombre();
    double getPrecio();
    Integer getStock();
    void mostrar();
    
    
    // Métodos por defecto para los compuestos
    default void agregar(IProductoComponent componente) {
        throw new UnsupportedOperationException("Operación no soportada");
    }

    default void eliminar(IProductoComponent componente) {
        throw new UnsupportedOperationException("Operación no soportada");
    }

    default List<IProductoComponent> getComponentes() {
        throw new UnsupportedOperationException("Operación no soportada");
    }
}
