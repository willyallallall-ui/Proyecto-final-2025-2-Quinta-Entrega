/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author Willi
 */
import observer.IObserver;

/**
 * Representa un cliente remitente que se suscribe
 * a una agencia de encomiendas para recibir notificaciones
 */
public class ClienteRemitente implements IObserver {
    private int id;
    private String nombre;
    private String cedula;
    private String telefono;
    private String email;
    private String direccion;
    private String agenciaSuscrita; // Envia, Servientrega, Rapidisimo
    
    private static int contadorId = 1;
    
    public ClienteRemitente(String nombre, String cedula, String telefono, 
                           String email, String direccion, String agenciaSuscrita) {
        this.id = contadorId++;
        this.nombre = nombre;
        this.cedula = cedula;
        this.telefono = telefono;
        this.email = email;
        this.direccion = direccion;
        this.agenciaSuscrita = agenciaSuscrita;
    }
    
    @Override
    public void actualizar(SolicitudEnvio solicitud) {
        System.out.println("\n___________________________________________");
        System.out.println(" NOTIFICACIÓN PARA: " + nombre);
        System.out.println("___________________________________________");
        System.out.println("Estimado/a " + nombre + ",");
        System.out.println("Su solicitud #" + solicitud.getId() + " ha cambiado de estado:");
        System.out.println("Estado actual: " + solicitud.getEstado());
        System.out.println("Agencia: " + agenciaSuscrita);
        System.out.println("Email enviado a: " + email);
        System.out.println("___________________________________________\n");
    }
    
    // Getters y Setters
    public int getId() { return id; }
    public String getNombre() { return nombre; }
    public String getCedula() { return cedula; }
    public String getTelefono() { return telefono; }
    public String getEmail() { return email; }
    public String getDireccion() { return direccion; }
    public String getAgenciaSuscrita() { return agenciaSuscrita; }
    
    public void setNombre(String nombre) { this.nombre = nombre; }
    public void setTelefono(String telefono) { this.telefono = telefono; }
    public void setEmail(String email) { this.email = email; }
    public void setDireccion(String direccion) { this.direccion = direccion; }
}