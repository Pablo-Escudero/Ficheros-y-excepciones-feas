import java.io.Serializable;

public class Proveedor implements Serializable {

    private String id;
    private String nombre;

    public Proveedor(String id, String nombre) {
        this.id = id;
        this.nombre = nombre;
    }

    public String getId() { return id; }

    public String getNombre() { return nombre; }

    @Override
    public String toString() {
        return "Proveedor ID=" + id + ", Nombre=" + nombre;
    }
}
