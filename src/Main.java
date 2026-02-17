import java.util.Scanner;
import java.io.File;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Portafolio portafolio = null;

        String archivo = "portafolio.dat";

        // ===============================
        // CARGAR AL INICIAR
        // ===============================
        try {
            File f = new File(archivo);

            if (f.exists()) {
                portafolio = Portafolio.cargarDesdeArchivo(archivo);
                System.out.println("✅ Portafolio cargado desde archivo.");
            } else {
                portafolio = new Portafolio(10, 10, 20);
                System.out.println("📌 No existe archivo. Portafolio nuevo creado.");
            }

        } catch (Exception e) {
            portafolio = new Portafolio(10, 10, 20);
            System.out.println("⚠️ Error cargando archivo, se inicia vacío.");
        }

        // ===============================
        // MENÚ PRINCIPAL
        // ===============================
        int opcion;

        do {
            System.out.println("\n===============================");
            System.out.println("   SISTEMA PORTAFOLIO TIENDA");
            System.out.println("===============================");
            System.out.println("1. Registrar proveedor");
            System.out.println("2. Registrar cliente");
            System.out.println("3. Registrar producto");
            System.out.println("4. Listar proveedores");
            System.out.println("5. Listar clientes");
            System.out.println("6. Listar productos");
            System.out.println("7. Buscar producto por código");
            System.out.println("8. Aumentar stock");
            System.out.println("9. Vender producto");
            System.out.println("10. Guardar portafolio");
            System.out.println("11. Cargar portafolio");
            System.out.println("0. Salir");
            System.out.print("Seleccione opción: ");

            opcion = sc.nextInt();
            sc.nextLine();

            try {

                switch (opcion) {

                    // ===============================
                    case 1: // Registrar proveedor
                        System.out.print("ID proveedor: ");
                        String idProv = sc.nextLine();

                        System.out.print("Nombre proveedor: ");
                        String nomProv = sc.nextLine();

                        portafolio.registrarProveedor(idProv, nomProv);
                        System.out.println("✅ Proveedor registrado.");
                        break;

                    // ===============================
                    case 2: // Registrar cliente
                        System.out.print("ID cliente: ");
                        String idCli = sc.nextLine();

                        System.out.print("Nombre cliente: ");
                        String nomCli = sc.nextLine();

                        portafolio.registrarCliente(idCli, nomCli);
                        System.out.println("✅ cliente registrado.");
                        break;

                    // ===============================
                    case 3: // Registrar producto
                        System.out.print("Código producto: ");
                        String cod = sc.nextLine();

                        System.out.print("Nombre producto: ");
                        String nomProd = sc.nextLine();

                        System.out.print("Precio: ");
                        double precio = sc.nextDouble();

                        System.out.print("Stock inicial: ");
                        int stock = sc.nextInt();
                        sc.nextLine();

                        System.out.print("ID proveedor: ");
                        String provProd = sc.nextLine();

                        portafolio.registrarProducto(cod, nomProd, precio, stock, provProd);
                        System.out.println("✅ Producto registrado.");
                        break;

                    // ===============================
                    case 4: // Listar proveedores
                        portafolio.listarProveedores();
                        break;

                    // ===============================
                    case 5: // Listar clientes
                        portafolio.listarClientes();
                        break;

                    // ===============================
                    case 6: // Listar productos
                        portafolio.listarProductos();
                        break;

                    // ===============================
                    case 7: // Buscar producto
                        System.out.print("Código a buscar: ");
                        String buscarCod = sc.nextLine();

                        Producto p = portafolio.buscarProducto(buscarCod);
                        System.out.println("✅ Producto encontrado:");
                        System.out.println(p);
                        break;

                    // ===============================
                    case 8: // Aumentar stock
                        System.out.print("Código producto: ");
                        String codStock = sc.nextLine();

                        System.out.print("Cantidad a aumentar: ");
                        int cantAum = sc.nextInt();
                        sc.nextLine();

                        portafolio.aumentarStock(codStock, cantAum);
                        System.out.println("✅ Stock actualizado.");
                        break;

                    // ===============================
                    case 9: // Vender producto
                        System.out.print("Código producto: ");
                        String codVenta = sc.nextLine();

                        System.out.print("Cantidad a vender: ");
                        int cantVen = sc.nextInt();
                        sc.nextLine();

                        portafolio.vender(codVenta, cantVen);
                        System.out.println("✅ Venta realizada.");
                        break;

                    // ===============================
                    case 10: // Guardar
                        portafolio.guardarEnArchivo(archivo);
                        System.out.println("💾 Portafolio guardado.");
                        break;

                    // ===============================
                    case 11: // Cargar
                        portafolio = Portafolio.cargarDesdeArchivo(archivo);
                        System.out.println("📂 Portafolio cargado correctamente.");
                        break;

                    // ===============================
                    case 0: // Salir
                        portafolio.guardarEnArchivo(archivo);
                        System.out.println("👋 Saliendo... Guardado automático realizado.");
                        break;

                    default:
                        System.out.println("❌ Opción inválida.");
                }

            } catch (Exception e) {
                System.out.println("⚠️ Error: " + e.getMessage());
            }

        } while (opcion != 0);

        sc.close();
    }
}
