/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
/*
 * Clase TarjetaCredito - Modelo
 * Representa una tarjeta de crédito para pagos
 */
package modelo;

/**
 * @author Willi
 */
public class TarjetaCredito {
    private String numeroTarjeta;
    private String nombreTitular;
    private String fechaExpiracion; // MM/YY
    private String cvv;
    private String tipoTarjeta; // "Visa", "Mastercard", "American Express"
    
    public TarjetaCredito(String numeroTarjeta, String nombreTitular, 
                         String fechaExpiracion, String cvv) {
        this.numeroTarjeta = numeroTarjeta;
        this.nombreTitular = nombreTitular;
        this.fechaExpiracion = fechaExpiracion;
        this.cvv = cvv;
        this.tipoTarjeta = determinarTipoTarjeta(numeroTarjeta);
    }
    
    private String determinarTipoTarjeta(String numero) {
        if (numero.startsWith("4")) {
            return "Visa";
        } else if (numero.startsWith("5")) {
            return "Mastercard";
        } else if (numero.startsWith("3")) {
            return "American Express";
        }
        return "Desconocida";
    }
    
    public String getNumeroEnmascarado() {
        if (numeroTarjeta.length() >= 4) {
            return "**** **** **** " + numeroTarjeta.substring(numeroTarjeta.length() - 4);
        }
        return "****";
    }
    
    public boolean validarTarjeta() {
        // Validación básica
        if (numeroTarjeta == null || numeroTarjeta.length() < 13 || numeroTarjeta.length() > 19) {
            return false;
        }
        if (cvv == null || cvv.length() < 3 || cvv.length() > 4) {
            return false;
        }
        if (fechaExpiracion == null || !fechaExpiracion.matches("\\d{2}/\\d{2}")) {
            return false;
        }
        return true;
    }
    
    // Getters
    public String getNumeroTarjeta() { return numeroTarjeta; }
    public String getNombreTitular() { return nombreTitular; }
    public String getFechaExpiracion() { return fechaExpiracion; }
    public String getCvv() { return cvv; }
    public String getTipoTarjeta() { return tipoTarjeta; }
}