package entity;

import java.time.LocalDate;

public class Venta {
	private String numeroFactura;
    private LocalDate fechaVenta;
    private Producto producto;
    private int cantidad;
    private double precioUnitario;
    private Cliente cliente;
    private Vendedor vendedor;
    private String metodoPago;   // Ej: efectivo, tarjeta, transferencia
    private String monedaLocal;  // Ej: PEN, USD, CNY

    // Constructor
    public Venta(String numeroFactura, LocalDate fechaVenta, Producto producto, int cantidad,
                 double precioUnitario, Cliente cliente, Vendedor vendedor, 
                 String metodoPago, String monedaLocal) {
        this.numeroFactura = numeroFactura;
        this.fechaVenta = fechaVenta;
        this.producto = producto;
        this.cantidad = cantidad;
        this.precioUnitario = precioUnitario;
        this.cliente = cliente;
        this.vendedor = vendedor;
        this.metodoPago = metodoPago;
        this.monedaLocal = monedaLocal;
    }

    // Getters y Setters
    public String getNumeroFactura() { return numeroFactura; }
    public void setNumeroFactura(String numeroFactura) { this.numeroFactura = numeroFactura; }

    public LocalDate getFechaVenta() { return fechaVenta; }
    public void setFechaVenta(LocalDate fechaVenta) { this.fechaVenta = fechaVenta; }

    public Producto getProducto() { return producto; }
    public void setProducto(Producto producto) { this.producto = producto; }

    public int getCantidad() { return cantidad; }
    public void setCantidad(int cantidad) { this.cantidad = cantidad; }

    public double getPrecioUnitario() { return precioUnitario; }
    public void setPrecioUnitario(double precioUnitario) { this.precioUnitario = precioUnitario; }

    public Cliente getCliente() { return cliente; }
    public void setCliente(Cliente cliente) { this.cliente = cliente; }

    public Vendedor getVendedor() { return vendedor; }
    public void setVendedor(Vendedor vendedor) { this.vendedor = vendedor; }

    public String getMetodoPago() { return metodoPago; }
    public void setMetodoPago(String metodoPago) { this.metodoPago = metodoPago; }

    public String getMonedaLocal() { return monedaLocal; }
    public void setMonedaLocal(String monedaLocal) { this.monedaLocal = monedaLocal; }

    @Override
    public String toString() {
        return "Venta{" +
                "numeroFactura='" + numeroFactura + '\'' +
                ", fechaVenta=" + fechaVenta +
                ", producto=" + producto.getNombre() +
                ", cantidad=" + cantidad +
                ", precioUnitario=" + precioUnitario +
                ", cliente=" + cliente.getNombre() +
                ", vendedor=" + vendedor.getNombre() +
                ", metodoPago='" + metodoPago + '\'' +
                ", monedaLocal='" + monedaLocal + '\'' +
                '}';
    }
}
