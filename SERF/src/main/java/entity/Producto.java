package entity;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import patron.observer.ObservadorProducto;
import patron.observer.SujetoProducto;
import patron.state.EstadoDisponible;
import patron.state.EstadoProducto;
import patron.stratey.EstrategiaPrecio;

public class Producto implements Cloneable, SujetoProducto {
    private String codigo;
    private String nombre;
    private double precio;
    private String descripcion;
    private CategoriaProducto categoria;
    private double costoImportacion;
    private double precioVenta;
    private String proveedor;
    private final LocalDate fechaImportacion;
    private int stock;
    private EstadoProducto estado;
    private EstrategiaPrecio estrategiaPrecio;
    
  	public void setEstrategiaPrecio(EstrategiaPrecio estrategiaPrecio) {
		this.estrategiaPrecio = estrategiaPrecio;
	}
	public double obtenerPrecioFinal() {
	    if (estrategiaPrecio == null) {
	        throw new IllegalStateException("Debe asignar una estrategia de precio.");
	    }
	    return estrategiaPrecio.calcularPrecioFinal(this);
	}

	public String getDescripcion() {
		return descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	public CategoriaProducto getCategoria() {
		return categoria;
	}

	public void setCategoria(CategoriaProducto categoria) {
		this.categoria = categoria;
	}

	public double getCostoImportacion() {
		return costoImportacion;
	}

	public void setCostoImportacion(double costoImportacion) {
		this.costoImportacion = costoImportacion;
	}

	public double getPrecioVenta() {
		return precioVenta;
	}

	public void setPrecioVenta(double precioVenta) {
		this.precioVenta = precioVenta;
	}

	public String getProveedor() {
		return proveedor;
	}

	public void setProveedor(String proveedor) {
		this.proveedor = proveedor;
	}

	public LocalDate getFechaImportacion() {
		return fechaImportacion;
	}

	public List<ObservadorProducto> getObservadores() {
		return observadores;
	}

	private final List<ObservadorProducto> observadores = new ArrayList<>();

    // ---------------------------------------------------
    // Constructor Builder
    // ---------------------------------------------------
    public Producto(Builder b) {
        this.codigo = b.codigo;
        this.nombre = b.nombre;
        this.precio = b.precio;
        this.descripcion = b.descripcion;
        this.categoria = b.categoria;
        this.costoImportacion = b.costoImportacion;
        this.precioVenta = b.precioVenta;
        this.proveedor = b.proveedor;
        this.fechaImportacion = b.fechaImportacion;
        this.stock = b.stock;
         // Estado inicial obligatorio
        this.estado = new EstadoDisponible();
        notificarObservadores("Estado inicial: Disponible");
    }

    // ---------------------------------------------------
    // Getters y Setters
    // ---------------------------------------------------
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public int getStock() { return stock; }
    public void setStock(int stock) { this.stock = stock; }

    public double getPrecio() { return precio; }
    public void setPrecio(double precio) { this.precio = precio; }

    public String getCodigo() { return codigo; }
    public void setCodigo(String codigo) { this.codigo = codigo; }

    public EstadoProducto getEstado() { return estado; }

    // ---------------------------------------------------
    // Patron STATE + OBSERVER integrados
    // ---------------------------------------------------
    public void actualizarStockConEstado(int nuevoStock) {
       estado.manejarActualizacionStock(this, nuevoStock);

        notificarObservadores(
               "Stock actualizado: " + nuevoStock +
               " | Estado actual: " + estado.getNombreEstado()
       );
    }

    public void setEstado(EstadoProducto nuevoEstado) {
       this.estado = nuevoEstado;

       notificarObservadores(
              "Cambio de Estado → " + nuevoEstado.getNombreEstado()
        );
    }
    
    //public void setEstado(EstadoProducto nuevoEstado) {
      //  this.estado = nuevoEstado;
   // }

    // ---------------------------------------------------
    // Patron OBSERVER
    // ---------------------------------------------------
    @Override
    public void agregarObservador(ObservadorProducto observador) {
        observadores.add(observador);
    }

    @Override
    public void eliminarObservador(ObservadorProducto observador) {
        observadores.remove(observador);
    }

    @Override
    public void notificarObservadores(String mensaje) {
        observadores.forEach(o -> o.notificarCambio(mensaje));
    }

    // ---------------------------------------------------
    // Patron PROTOTYPE
    // ---------------------------------------------------
    @Override
    public Producto clone() {
        return new Builder()
                .codigo(this.codigo)
                .nombre(this.nombre)
                .descripcion(this.descripcion)
                .categoria(this.categoria)
                .costoImportacion(this.costoImportacion)
                .precioVenta(this.precioVenta)
                .proveedor(this.proveedor)
                .fechaImportacion(this.fechaImportacion)
                .precio(this.precio)       // ✔ corregido
                .stock(this.stock)
                .build();
    }

    // ---------------------------------------------------
    // Builder interno
    // ---------------------------------------------------
    public static class Builder {
        private String codigo;
        private String nombre;
        private double precio;
        private String descripcion;
        private CategoriaProducto categoria;
        private double costoImportacion;
        private double precioVenta;
        private String proveedor;
        private LocalDate fechaImportacion;
        private int stock;

        public Builder codigo(String codigo){ this.codigo = codigo; return this; }
        public Builder nombre(String nombre){ this.nombre = nombre; return this; }
        public Builder precio(double precio){ this.precio = precio; return this; }
        public Builder descripcion(String descripcion){ this.descripcion = descripcion; return this; }
        public Builder categoria(CategoriaProducto categoria){ this.categoria = categoria; return this; }
        public Builder costoImportacion(double costo){ this.costoImportacion = costo; return this; }
        public Builder precioVenta(double precio){ this.precioVenta = precio; return this; }
        public Builder proveedor(String proveedor){ this.proveedor = proveedor; return this; }
        public Builder fechaImportacion(LocalDate fecha){ this.fechaImportacion = fecha; return this; }
        public Builder stock(int stock){ this.stock = stock; return this; }

        public Producto build(){ return new Producto(this); }
    }

    @Override
    public String toString() {
        return nombre + " (" + codigo + ") - Stock: " + stock + " - Precio: " + precioVenta;
    }
}
