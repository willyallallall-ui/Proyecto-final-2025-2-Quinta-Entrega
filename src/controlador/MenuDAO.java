/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

/**
 *
 * @author Willi
 */
import daoimpl.ClienteDAOImpl;
import daoimpl.SolicitudDAOImpl;
import modelo.ClienteRemitente;
import modelo.SolicitudEnvio;
import java.util.List;
import java.util.Scanner;

/**
 * Clase para demostrar el uso del patrón DAO
 */
public class MenuDAO {
    
    private static ClienteDAOImpl clienteDAO = new ClienteDAOImpl();
    private static SolicitudDAOImpl solicitudDAO = new SolicitudDAOImpl();
    private static Scanner scanner = new Scanner(System.in);
    
    public static void mostrarMenuDAO(ClienteRemitente clienteActual) {
        boolean continuar = true;
        
        while (continuar) {
            System.out.println("\n___________________________________________");
            System.out.println("       GESTIÓN DE DATOS (Patrón DAO)         ");
            System.out.println("___________________________________________");
            System.out.println("1. Ver mis datos (Buscar en BD)");
            System.out.println("2. Actualizar mis datos");
            System.out.println("3. Ver mis solicitudes");
            System.out.println("4. Ver todas las solicitudes de mi agencia");
            System.out.println("5. Consultar solicitud por ID");
            System.out.println("6. Volver al menú principal");
            System.out.print("\nSeleccione una opción: ");
            
            int opcion = scanner.nextInt();
            scanner.nextLine();
            
            switch (opcion) {
                case 1:
                    verDatosCliente(clienteActual);
                    break;
                case 2:
                    actualizarDatosCliente(clienteActual);
                    break;
                case 3:
                    verMisSolicitudes(clienteActual);
                    break;
                case 4:
                    verSolicitudesPorAgencia(clienteActual);
                    break;
                case 5:
                    consultarSolicitudPorId();
                    break;
                case 6:
                    continuar = false;
                    break;
                default:
                    System.out.println(" Opción inválida");
            }
        }
    }
    
    private static void verDatosCliente(ClienteRemitente cliente) {
        System.out.println("\n DATOS DEL CLIENTE (desde BD)");
        System.out.println("___________________________________________");
        
        // Buscar en la base de datos usando el DAO
        ClienteRemitente clienteBD = clienteDAO.obtenerPorId(cliente.getId());
        
        if (clienteBD != null) {
            System.out.println("ID: " + clienteBD.getId());
            System.out.println("Nombre: " + clienteBD.getNombre());
            System.out.println("Cédula: " + clienteBD.getCedula());
            System.out.println("Teléfono: " + clienteBD.getTelefono());
            System.out.println("Email: " + clienteBD.getEmail());
            System.out.println("Dirección: " + clienteBD.getDireccion());
            System.out.println("Agencia: " + clienteBD.getAgenciaSuscrita());
        } else {
            System.out.println(" Cliente no encontrado en BD");
        }
    }
    
    private static void actualizarDatosCliente(ClienteRemitente cliente) {
        System.out.println("\n️ ACTUALIZAR DATOS");
        System.out.println("___________________________________________");
        System.out.println("¿Qué desea actualizar?");
        System.out.println("1. Teléfono");
        System.out.println("2. Email");
        System.out.println("3. Dirección");
        System.out.print("Opción: ");
        
        int opcion = scanner.nextInt();
        scanner.nextLine();
        
        switch (opcion) {
            case 1:
                System.out.print("Nuevo teléfono: ");
                String telefono = scanner.nextLine();
                cliente.setTelefono(telefono);
                break;
            case 2:
                System.out.print("Nuevo email: ");
                String email = scanner.nextLine();
                cliente.setEmail(email);
                break;
            case 3:
                System.out.print("Nueva dirección: ");
                String direccion = scanner.nextLine();
                cliente.setDireccion(direccion);
                break;
            default:
                System.out.println(" Opción inválida");
                return;
        }
        
        // Actualizar en la base de datos usando el DAO
        clienteDAO.actualizar(cliente);
        System.out.println(" Datos actualizados correctamente");
    }
    
    private static void verMisSolicitudes(ClienteRemitente cliente) {
        System.out.println("\n MIS SOLICITUDES DE ENVÍO");
        System.out.println("___________________________________________");
        
        List<SolicitudEnvio> solicitudes = solicitudDAO.obtenerPorCliente(cliente.getId());
        
        if (solicitudes.isEmpty()) {
            System.out.println("No tiene solicitudes registradas.");
        } else {
            for (SolicitudEnvio s : solicitudes) {
                System.out.println("\n- Solicitud #" + s.getId());
                System.out.println("  Origen: " + s.getCiudadOrigen());
                System.out.println("  Destino: " + s.getCiudadDestino());
                System.out.println("  Tipo: " + s.getTipoProducto());
                System.out.println("  Estado: " + s.getEstado());
                System.out.println("  Costo: $" + s.getCostoEnvio());
            }
        }
    }
    
    private static void verSolicitudesPorAgencia(ClienteRemitente cliente) {
        System.out.println("\n SOLICITUDES DE " + cliente.getAgenciaSuscrita());
        System.out.println("___________________________________________");
        
        // Obtener todos los clientes de la misma agencia
        List<ClienteRemitente> clientesAgencia = clienteDAO.obtenerPorAgencia(
            cliente.getAgenciaSuscrita()
        );
        
        System.out.println("Total clientes en " + cliente.getAgenciaSuscrita() + ": " 
                          + clientesAgencia.size());
        
        // Mostrar todas las solicitudes
        List<SolicitudEnvio> todasSolicitudes = solicitudDAO.obtenerTodos();
        System.out.println("Total solicitudes en el sistema: " + todasSolicitudes.size());
        
        if (!todasSolicitudes.isEmpty()) {
            System.out.println("\nDetalle de solicitudes:");
            for (SolicitudEnvio s : todasSolicitudes) {
                ClienteRemitente clienteSolicitud = clienteDAO.obtenerPorId(s.getClienteId());
                if (clienteSolicitud != null && 
                    clienteSolicitud.getAgenciaSuscrita().equals(cliente.getAgenciaSuscrita())) {
                    System.out.println("\n- Solicitud #" + s.getId());
                    System.out.println("  Cliente: " + clienteSolicitud.getNombre());
                    System.out.println("  Ruta: " + s.getCiudadOrigen() + " → " + s.getCiudadDestino());
                    System.out.println("  Estado: " + s.getEstado());
                }
            }
        }
    }
    
    private static void consultarSolicitudPorId() {
        System.out.print("\n Ingrese el ID de la solicitud: ");
        int id = scanner.nextInt();
        scanner.nextLine();
        
        SolicitudEnvio solicitud = solicitudDAO.obtenerPorId(id);
        
        if (solicitud != null) {
            System.out.println("\n Solicitud encontrada:");
            System.out.println("___________________________________________");
            System.out.println("ID: " + solicitud.getId());
            System.out.println("Cliente ID: " + solicitud.getClienteId());
            System.out.println("Origen: " + solicitud.getCiudadOrigen());
            System.out.println("Destino: " + solicitud.getCiudadDestino());
            System.out.println("Tipo: " + solicitud.getTipoProducto());
            System.out.println("Valor declarado: $" + solicitud.getValorDeclarado());
            System.out.println("Estado: " + solicitud.getEstado());
            System.out.println("Costo envío: $" + solicitud.getCostoEnvio());
        } else {
            System.out.println(" Solicitud no encontrada en la BD");
        }
    }
}