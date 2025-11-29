/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
/*
 * Sistema Principal de Encomiendas
 * Integra todos los casos de uso y patrones de diseño
 */
package controlador;

import modelo.*;
import servicio.*;
import adapter.AdaptadorGeolocalizacion;
import daoimpl.ClienteDAOImpl;
import daoimpl.SolicitudDAOImpl;
import controlador.ControladorEnvio.CotizacionEnvio;
import java.util.Scanner;
import java.util.List;

/**
 * @author Willi
 */
public class SistemaEncomiendas {
    
    private Scanner scanner;
    private CatalogoProductos catalogo;
    private ServicioPago servicioPago;
    private ControladorEnvio controladorEnvio;
    private ClienteDAOImpl clienteDAO;
    private SolicitudDAOImpl solicitudDAO;
    
    public SistemaEncomiendas() {
        this.scanner = new Scanner(System.in);
        this.catalogo = new CatalogoProductos();
        this.servicioPago = new ServicioPago();
        this.controladorEnvio = new ControladorEnvio();
        this.clienteDAO = new ClienteDAOImpl();
        this.solicitudDAO = new SolicitudDAOImpl();
    }
    
    public void iniciar() {
        mostrarBienvenida();
        
        // PASO 1: Registro/Inicio de sesión del cliente
        ClienteRemitente cliente = registrarOIniciarSesion();
        
        // Guardar cliente en BD (Patrón DAO)
        clienteDAO.crear(cliente);
        
        boolean continuar = true;
        while (continuar) {
            mostrarMenuPrincipal();
            int opcion = scanner.nextInt();
            scanner.nextLine();
            
            switch (opcion) {
                case 1:
                    // FLUJO COMPLETO: Catálogo → Pago → Envío
                    procesarEnvioCompleto(cliente);
                    break;
                case 2:
                    // Ver estado de envíos (Patrón Observer)
                    verEstadoEnvios(cliente);
                    break;
                case 3:
                    // Gestión de datos (Patrón DAO)
                    MenuDAO.mostrarMenuDAO(cliente);
                    break;
                case 4:
                    // Ver información de rutas (Patrón Adapter)
                    consultarInformacionRutas();
                    break;
                case 5:
                    System.out.println("\n ¡Gracias por usar nuestro servicio!\n");
                    continuar = false;
                    break;
                default:
                    System.out.println(" Opción inválida");
            }
        }
    }
    
    private void mostrarBienvenida() {
        System.out.println("\n__________________________________________________");
        System.out.println("                                                       ");
        System.out.println("          SISTEMA DE ENCOMIENDAS EXPRESS          ");
        System.out.println("                                                       ");
        System.out.println("                                                       ");
        System.out.println("__________________________________________________\n");
    }
    
    private void mostrarMenuPrincipal() {
        System.out.println("\n_____________________________________");
        System.out.println("          MENÚ PRINCIPAL                ");
        System.out.println("_____________________________________");
        System.out.println("1.  Realizar nuevo envío (Catálogo + Pago)");
        System.out.println("2.  Ver estado de mis envíos");
        System.out.println("3.  Gestión de datos (DAO)");
        System.out.println("4. ️  Consultar información de rutas");
        System.out.println("5.  Salir");
        System.out.print("\n Seleccione una opción: ");
    }
    
    private ClienteRemitente registrarOIniciarSesion() {
        System.out.println("_____________________________________");
        System.out.println("       REGISTRO DE CLIENTE              ");
        System.out.println("_____________________________________\n");
        
        System.out.print(" Nombre completo: ");
        String nombre = scanner.nextLine();
        
        System.out.print(" Cédula: ");
        String cedula = scanner.nextLine();
        
        System.out.print(" Teléfono: ");
        String telefono = scanner.nextLine();
        
        System.out.print(" Email: ");
        String email = scanner.nextLine();
        
        System.out.print(" Dirección: ");
        String direccion = scanner.nextLine();
        
        System.out.println("\n Seleccione su agencia suscrita:");
        System.out.println("1. Envia");
        System.out.println("2. Servientrega");
        System.out.println("3. Rapidísimo");
        System.out.print("Opción: ");
        int opcionAgencia = scanner.nextInt();
        scanner.nextLine();
        
        String agencia = switch (opcionAgencia) {
            case 1 -> "Envia";
            case 2 -> "Servientrega";
            case 3 -> "Rapidísimo";
            default -> "Envia";
        };
        
        ClienteRemitente cliente = new ClienteRemitente(nombre, cedula, telefono, 
                                                        email, direccion, agencia);
        
        System.out.println("\n Cliente registrado exitosamente!");
        System.out.println(" Agencia suscrita: " + agencia);
        
        return cliente;
    }
    
    private void procesarEnvioCompleto(ClienteRemitente cliente) {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("          PROCESO COMPLETO DE ENVÍO");
        System.out.println("=".repeat(60));
        
        
        System.out.println("\n PASO 1: SELECCIÓN DE PRODUCTO\n");
        
        Producto productoSeleccionado = seleccionarProductoCatalogo();
        if (productoSeleccionado == null) {
            System.out.println(" No se seleccionó ningún producto.");
            return;
        }
        
        
        System.out.println("\n PASO 2: DATOS DEL DESTINATARIO\n");
        
        Destinatario destinatario = ingresarDatosDestinatario();
        destinatario.mostrarDatos();
        
        System.out.println(" PASO 3: INFORMACIÓN DE ENVÍO\n");
        
        System.out.print(" Ciudad de origen: ");
        String origen = scanner.nextLine();
        
        String destino = destinatario.getCiudad();
        
        // Usar el Adapter para calcular costos
        CotizacionEnvio cotizacion = controladorEnvio.cotizarEnvio(
            origen, destino, productoSeleccionado.getCategoria(), 
            productoSeleccionado.getPrecio()
        );
        
        cotizacion.mostrar();
        
        System.out.println("🎯 PASO 4: PROCESO DE PAGO\n");
        
        double totalAPagar = productoSeleccionado.getPrecio() + cotizacion.getCostoEnvio();
        servicioPago.mostrarResumenPago(productoSeleccionado.getPrecio(), 
                                        cotizacion.getCostoEnvio(), totalAPagar);
        
        System.out.print("¿Desea proceder con el pago? (S/N): ");
        String confirmacion = scanner.nextLine();
        
        if (!confirmacion.equalsIgnoreCase("S")) {
            System.out.println(" Pago cancelado.\n");
            return;
        }
        
        TarjetaCredito tarjeta = servicioPago.solicitarDatosTarjeta(scanner);
        boolean pagoExitoso = servicioPago.procesarPago(tarjeta, totalAPagar);
        
        if (!pagoExitoso) {
            System.out.println(" No se pudo completar el pago. Intente nuevamente.\n");
            return;
        }
        
        System.out.println("\n PASO 5: REGISTRO DE SOLICITUD\n");
        
        SolicitudEnvio solicitud = new SolicitudEnvio(
            cliente.getId(), origen, destino, 
            productoSeleccionado.getCategoria(), 
            productoSeleccionado.getPrecio()
        );
        
        solicitud.setCostoEnvio(cotizacion.getCostoEnvio());
        
        // Patrón Observer: Cliente se suscribe a la solicitud
        solicitud.suscribir(cliente);
        
        // Patrón DAO: Guardar solicitud en BD
        solicitudDAO.crear(solicitud);
        
        // Cambiar estado automáticamente a "Pagado" (activará notificación)
        solicitud.cambiarEstado("Pagado");
        
        System.out.println("\n ¡ENVÍO REGISTRADO EXITOSAMENTE!");
        System.out.println("_____________________________________");
        System.out.println(" Producto: " + productoSeleccionado.getNombre());
        System.out.println(" Destinatario: " + destinatario.getNombre());
        System.out.println(" ID Solicitud: #" + solicitud.getId());
        System.out.println(" Estado: " + solicitud.getEstado());
        System.out.println("_____________________________________\n");
        
        // Simular cambios de estado
        simularSeguimientoEnvio(solicitud);
    }
    
    private Producto seleccionarProductoCatalogo() {
        catalogo.mostrarCategorias();
        
        System.out.print("\n Seleccione una categoría (número): ");
        int categoriaIndex = scanner.nextInt() - 1;
        scanner.nextLine();
        
        List<String> categorias = catalogo.obtenerNombresCategorias();
        if (categoriaIndex < 0 || categoriaIndex >= categorias.size()) {
            System.out.println(" Categoría inválida.");
            return null;
        }
        
        String categoriaSeleccionada = categorias.get(categoriaIndex);
        catalogo.mostrarProductosPorCategoria(categoriaSeleccionada);
        
        System.out.print("\n Seleccione un producto (número): ");
        int productoIndex = scanner.nextInt() - 1;
        scanner.nextLine();
        
        Producto producto = catalogo.obtenerProducto(categoriaSeleccionada, productoIndex);
        
        if (producto != null) {
            System.out.println("\n Producto seleccionado:");
            producto.mostrarDetalles();
        }
        
        return producto;
    }
    
    private Destinatario ingresarDatosDestinatario() {
        System.out.print(" Nombre del destinatario: ");
        String nombre = scanner.nextLine();
        
        System.out.print(" Cédula: ");
        String cedula = scanner.nextLine();
        
        System.out.print(" Teléfono: ");
        String telefono = scanner.nextLine();
        
        System.out.print(" Dirección: ");
        String direccion = scanner.nextLine();
        
        System.out.print(" Ciudad de destino: ");
        String ciudad = scanner.nextLine();
        
        return new Destinatario(nombre, cedula, telefono, direccion, ciudad);
    }
    
    private void simularSeguimientoEnvio(SolicitudEnvio solicitud) {
        System.out.print("\n¿Desea simular el seguimiento del envío? (S/N): ");
        String respuesta = scanner.nextLine();
        
        if (respuesta.equalsIgnoreCase("S")) {
            System.out.println("\n Simulando proceso de envío...\n");
            
            try {
                Thread.sleep(2000);
                solicitud.cambiarEstado("En Recolección");
                
                Thread.sleep(2000);
                solicitud.cambiarEstado("En Tránsito");
                
                Thread.sleep(2000);
                solicitud.cambiarEstado("En Distribución");
                
                Thread.sleep(2000);
                solicitud.cambiarEstado("Entregado");
                
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
    
    private void verEstadoEnvios(ClienteRemitente cliente) {
        System.out.println("\n_____________________________________");
        System.out.println("       ESTADO DE MIS ENVÍOS             ");
        System.out.println("_____________________________________\n");
        
        List<SolicitudEnvio> solicitudes = solicitudDAO.obtenerPorCliente(cliente.getId());
        
        if (solicitudes.isEmpty()) {
            System.out.println("📭 No tiene envíos registrados.\n");
            return;
        }
        
        for (SolicitudEnvio s : solicitudes) {
            System.out.println("_____________________________________");
            System.out.println(" Solicitud #" + s.getId());
            System.out.println(" Ruta: " + s.getCiudadOrigen() + " → " + s.getCiudadDestino());
            System.out.println(" Tipo: " + s.getTipoProducto());
            System.out.println(" Estado: " + s.getEstado());
            System.out.println(" Costo: $" + String.format("%.2f", s.getCostoEnvio()));
        }
        System.out.println("_____________________________________\n");
    }
    
    private void consultarInformacionRutas() {
        System.out.println("\n_____________________________________");
        System.out.println("      ️  CONSULTA DE RUTAS               ");
        System.out.println("_____________________________________\n");
        
        System.out.print(" Ciudad de origen: ");
        String origen = scanner.nextLine();
        
        System.out.print(" Ciudad de destino: ");
        String destino = scanner.nextLine();
        
        String infoRuta = controladorEnvio.obtenerDetalleRuta(origen, destino);
        System.out.println(infoRuta);
    }
    
    public static void main(String[] args) {
        SistemaEncomiendas sistema = new SistemaEncomiendas();
        sistema.iniciar();
    }
}