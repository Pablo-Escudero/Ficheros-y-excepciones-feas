import java.io.Serializable;

public class Producto implements Serializable {
    private String codigo;
    private String nombre;
    private double precio;
    private int stock;
    private String idProveedor;
    public Producto(String codigo, String nombre,
        double precio, int stock,
        String idProveedor) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.precio = precio;
        this.stock = stock;
        this.idProveedor = idProveedor;
    }

    public String getCodigo() {
        return codigo; }

    public int getStock() {
        return stock; }

    public void aumentarStock(int cantidad) {
        stock += cantidad;
    }

    public void disminuirStock(int cantidad) {
        stock -= cantidad;
    }

    public String getIdProveedor() {
        return idProveedor; }

    @Override
    public String toString() {
        return "Producto Código=" + codigo +
                ", Nombre=" + nombre +
                ", Precio=" + precio +
                ", Stock=" + stock +
                ", Proveedor=" + idProveedor;
    }
}
