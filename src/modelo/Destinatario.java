/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
/*
 * Clase Destinatario - Modelo
 * Representa el destinatario de una encomienda
 */
package modelo;

/**
 * @author Willi
 */
public class Destinatario {
    private int id;
    private String nombre;
    private String cedula;
    private String telefono;
    private String direccion;
    private String ciudad;
    
    private static int contadorId = 1;
    
    public Destinatario(String nombre, String cedula, String telefono, 
                       String direccion, String ciudad) {
        this.id = contadorId++;
        this.nombre = nombre;
        this.cedula = cedula;
        this.telefono = telefono;
        this.direccion = direccion;
        this.ciudad = ciudad;
    }
    
    public void mostrarDatos() {
        System.out.println("\n DATOS DEL DESTINATARIO");
        System.out.println("_____________________________________");
        System.out.println(" Nombre: " + nombre);
        System.out.println(" Cédula: " + cedula);
        System.out.println(" Teléfono: " + telefono);
        System.out.println(" Dirección: " + direccion);
        System.out.println(" Ciudad: " + ciudad);
        System.out.println("_____________________________________\n");
    }
    
    // Getters y Setters
    public int getId() { return id; }
    public String getNombre() { return nombre; }
    public String getCedula() { return cedula; }
    public String getTelefono() { return telefono; }
    public String getDireccion() { return direccion; }
    public String getCiudad() { return ciudad; }
    
    public void setNombre(String nombre) { this.nombre = nombre; }
    public void setTelefono(String telefono) { this.telefono = telefono; }
    public void setDireccion(String direccion) { this.direccion = direccion; }
}