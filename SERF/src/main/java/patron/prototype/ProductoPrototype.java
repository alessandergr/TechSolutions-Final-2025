package patron.prototype;

public class ProductoPrototype implements Cloneable {
	private String codigo;
    private String nombre;
    private double precio;
    private int stock;

    public ProductoPrototype(String codigo, String nombre, double precio, int stock) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.precio = precio;
        this.stock = stock;
    }

    // Getters y setters
    public String getCodigo() { return codigo; }
    public void setCodigo(String codigo) { this.codigo = codigo; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public double getPrecio() { return precio; }
    public void setPrecio(double precio) { this.precio = precio; }
    public int getStock() { return stock; }
    public void setStock(int stock) { this.stock = stock; }

    // Método clone correcto
    @Override
    public ProductoPrototype clone() {
        try {
            return (ProductoPrototype) super.clone(); // 🔹 funciona porque implementa Cloneable
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException("Error clonando producto", e);
        }
    }

    @Override
    public String toString() {
        return nombre + " (" + codigo + ") - Stock: " + stock + " - Precio: " + precio;
    }
}
