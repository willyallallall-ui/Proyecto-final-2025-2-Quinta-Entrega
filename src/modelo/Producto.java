/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
/*
 * Clase Producto - Modelo
 * Representa un producto del catálogo de la encomienda
 */
package modelo;

/**
 * @author Willi
 */
public class Producto {
    private int id;
    private String nombre;
    private String categoria; // "Documentos", "Paquetes Pequeños", "Paquetes Grandes"
    private String descripcion;
    private double precio;
    private double peso; // en kilogramos
    private boolean fragil;
    
    private static int contadorId = 1;
    
    public Producto(String nombre, String categoria, String descripcion, 
                   double precio, double peso, boolean fragil) {
        this.id = contadorId++;
        this.nombre = nombre;
        this.categoria = categoria;
        this.descripcion = descripcion;
        this.precio = precio;
        this.peso = peso;
        this.fragil = fragil;
    }
    
    public void mostrarDetalles() {
        System.out.println("\n " + nombre);
        System.out.println("   Categoría: " + categoria);
        System.out.println("   " + descripcion);
        System.out.println("    Precio: $" + String.format("%.2f", precio));
        System.out.println("  ️ Peso: " + peso + " kg");
        if (fragil) {
            System.out.println("  ️ FRÁGIL");
        }
    }
    
    // Getters y Setters
    public int getId() { return id; }
    public String getNombre() { return nombre; }
    public String getCategoria() { return categoria; }
    public String getDescripcion() { return descripcion; }
    public double getPrecio() { return precio; }
    public double getPeso() { return peso; }
    public boolean isFragil() { return fragil; }
    
    public void setNombre(String nombre) { this.nombre = nombre; }
    public void setPrecio(double precio) { this.precio = precio; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
}
