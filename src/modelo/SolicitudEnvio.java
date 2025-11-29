/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author Willi
 */
import observer.ISujeto;
import observer.IObserver;
import java.util.ArrayList;
import java.util.List;

/**
 * Representa una solicitud de envío de encomienda
 * Implementa el patrón Observer como Sujeto Observable
 */
public class SolicitudEnvio implements ISujeto {
    private int id;
    private int clienteId;
    private String ciudadOrigen;
    private String ciudadDestino;
    private String tipoProducto; // "Documentos" o "Paquetes"
    private double valorDeclarado;
    private String estado; // "Pendiente", "Pagado", "En Recolección", "En Tránsito", "Entregado"
    private double costoEnvio;
    
    // Lista de observadores (clientes suscritos)
    private List<IObserver> observadores;
    
    private static int contadorId = 1;
    
    public SolicitudEnvio(int clienteId, String ciudadOrigen, String ciudadDestino,
                         String tipoProducto, double valorDeclarado) {
        this.id = contadorId++;
        this.clienteId = clienteId;
        this.ciudadOrigen = ciudadOrigen;
        this.ciudadDestino = ciudadDestino;
        this.tipoProducto = tipoProducto;
        this.valorDeclarado = valorDeclarado;
        this.estado = "Pendiente";
        this.observadores = new ArrayList<>();
        this.costoEnvio = 0.0;
    }
    
    // Implementación del patrón Observer
    @Override
    public void suscribir(IObserver observer) {
        if (!observadores.contains(observer)) {
            observadores.add(observer);
        }
    }
    
    @Override
    public void desuscribir(IObserver observer) {
        observadores.remove(observer);
    }
    
    @Override
    public void notificar() {
        for (IObserver observer : observadores) {
            observer.actualizar(this);
        }
    }
    
    // Método para cambiar el estado y notificar automáticamente
    public void cambiarEstado(String nuevoEstado) {
        this.estado = nuevoEstado;
        System.out.println(" Estado de solicitud #" + id + " cambiado a: " + nuevoEstado);
        notificar(); // Notifica a todos los observadores
    }
    
    // Getters y Setters
    public int getId() { return id; }
    public int getClienteId() { return clienteId; }
    public String getCiudadOrigen() { return ciudadOrigen; }
    public String getCiudadDestino() { return ciudadDestino; }
    public String getTipoProducto() { return tipoProducto; }
    public double getValorDeclarado() { return valorDeclarado; }
    public String getEstado() { return estado; }
    public double getCostoEnvio() { return costoEnvio; }
    
    public void setCostoEnvio(double costoEnvio) { this.costoEnvio = costoEnvio; }
}