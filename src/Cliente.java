import java.io.Serializable;

public class Cliente implements Serializable {

    private String id;
    private String nombre;

    public Cliente(String id, String nombre) {
        this.id = id;
        this.nombre = nombre;
    }

    public String getId() {
        return id;
    }

    @Override
    public String toString() {
        return "Cliente ID=" + id + ", Nombre=" + nombre;
    }
}
