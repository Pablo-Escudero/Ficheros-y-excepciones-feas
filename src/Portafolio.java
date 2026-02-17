import Exceptions.*;

import java.io.*;

public class Portafolio implements Serializable {

    private Proveedor[] proveedores;
    private Cliente[] clientes;
    private Producto[] productos;

    private int numProveedores;
    private int numClientes;
    private int numProductos;

    public Portafolio(int capProv, int capCli, int capProd) {
        proveedores = new Proveedor[capProv];
        clientes = new Cliente[capCli];
        productos = new Producto[capProd];

        numProveedores = 0;
        numClientes = 0;
        numProductos = 0;
    }



    private Proveedor buscarProveedor(String id) {
        for (int i = 0; i < numProveedores; i++) {
            if (proveedores[i].getId().equals(id)) {
                return proveedores[i];
            }
        }
        return null;
    }

    public void registrarProveedor(String id, String nombre)
            throws CodigoDuplicadoException, CapacidadMaximaException {

        if (numProveedores >= proveedores.length) {
            throw new CapacidadMaximaException(" proveedores llenos");
        }
        if (buscarProveedor(id) != null) {
            throw new CodigoDuplicadoException("Proveedor con ID repetido");
        }
        proveedores[numProveedores++] = new Proveedor(id, nombre);
    }

    public void registrarProducto(String codigo, String nombre, double precio, int stock, String idProveedor)
            throws Exception {

        if (numProductos >= productos.length) {
            throw new CapacidadMaximaException("Array de productos lleno");
        }
        if (buscarProducto(codigo) != null) {
            throw new CodigoDuplicadoException("Código de producto repetido");
        }
        if (buscarProveedor(idProveedor) == null) {
            throw new ProveedorNoExisteException("el proveedor  no existe");
        }
        if (precio <= 0) {
            throw new IllegalArgumentException("el precio debe ser > 0");
        }
        if (stock < 0) {
            throw new IllegalArgumentException("el stock no puede ser negativo");
        }
        productos[numProductos++] = new Producto(codigo, nombre, precio, stock, idProveedor);
    }

    public Producto buscarProducto(String codigo)
            throws ProductoNoExisteException {

        for (int i = 0; i < numProductos; i++) {
            if (productos[i].getCodigo().equals(codigo)) {
                return productos[i];
            }
        }

        throw new ProductoNoExisteException("producto no encontrado");
    }

    public void vender(String codigo, int cantidad) throws Exception {

        Producto p = buscarProducto(codigo);
        if (cantidad > p.getStock()) {
            throw new StockInsuficienteException("stock insuficiente");
        }
        p.disminuirStock(cantidad);
    }

    public void listarProveedores() {

        System.out.println("\n LISTA PROVEEDORES:");

        if (numProveedores == 0) {
            System.out.println("no hay proveedores registrados.");
            return;
        }

        for (int i = 0; i < numProveedores; i++) {
            System.out.println(proveedores[i]);
        }
    }

    public void registrarCliente(String id, String nombre) throws CodigoDuplicadoException, CapacidadMaximaException {

        if (numClientes >= clientes.length)
            throw new CapacidadMaximaException(" clientes llenos");

        // verificar si estaá duplicado
        for (int i = 0; i < numClientes; i++) {
            if (clientes[i].getId().equals(id))
                throw new CodigoDuplicadoException("Cliente con ID repetido");
        }

        clientes[numClientes++] = new Cliente(id, nombre);
    }

    public void listarClientes() {

        System.out.println("\n LISTA DE CLIENTES:");

        if (numClientes == 0) {
            System.out.println("no hay clientes registrados.");
            return;
        }

        for (int i = 0; i < numClientes; i++) {
            System.out.println(clientes[i]);
        }
    }

    public void listarProductos() {
        System.out.println("\n PRODUCTOS:");
        if (numProductos == 0) {
            System.out.println("No hay productos registrados.");
            return;
        }
        for (int i = 0; i < numProductos; i++) {
            Producto p = productos[i];
            Proveedor prov = buscarProveedor(p.getIdProveedor());
            System.out.println(p);
            if (prov != null) {
                System.out.println("  Proveedor: " + prov.getNombre());
            }
        }
    }

    public void aumentarStock(String codigo, int cantidad) throws Exception {
        if (cantidad <= 0)
            throw new IllegalArgumentException("Cantidad debe ser positiva");
        Producto p = buscarProducto(codigo);
        p.aumentarStock(cantidad);
    }







    //todo guarda y carga fichero

    public void guardarEnArchivo(String nombreArchivo) throws IOException {
        ObjectOutputStream out =
                new ObjectOutputStream(new FileOutputStream(nombreArchivo));

        out.writeObject(this);
        out.close();
    }
    public static Portafolio cargarDesdeArchivo(String nombreArchivo)
            throws IOException, ClassNotFoundException {

        ObjectInputStream in = new ObjectInputStream(new FileInputStream(nombreArchivo));

        Portafolio p = (Portafolio) in.readObject();
        in.close();

        return p;
    }
}
