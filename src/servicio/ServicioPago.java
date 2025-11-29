/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
/*
 * Servicio de Pago con Tarjeta de Crédito
 * CASO DE USO 2: Método de Pago
 */
package servicio;

import modelo.TarjetaCredito;

/**
 * @author Willi
 */
public class ServicioPago {
    
    /**
     * Procesa un pago con tarjeta de crédito
     * @param tarjeta La tarjeta de crédito
     * @param monto El monto a pagar
     * @return true si el pago fue exitoso, false en caso contrario
     */
    public boolean procesarPago(TarjetaCredito tarjeta, double monto) {
        System.out.println("\n_____________________________________");
        System.out.println("       PROCESANDO PAGO...               ");
        System.out.println("_____________________________________\n");
        
        // Validar tarjeta
        if (!tarjeta.validarTarjeta()) {
            System.out.println(" Tarjeta inválida. Verifique los datos.\n");
            return false;
        }
        
        // Simular procesamiento
        System.out.println(" Conectando con el banco...");
        simularEspera(1000);
        
        System.out.println(" Validando tarjeta " + tarjeta.getTipoTarjeta() + "...");
        simularEspera(1000);
        
        System.out.println(" Verificando fondos disponibles...");
        simularEspera(1000);
        
        // Simular aprobación (90% de éxito)
        boolean aprobado = Math.random() < 0.9;
        
        if (aprobado) {
            System.out.println("\n ¡PAGO APROBADO!");
            System.out.println("_____________________________________");
            System.out.println(" Tarjeta: " + tarjeta.getNumeroEnmascarado());
            System.out.println(" Titular: " + tarjeta.getNombreTitular());
            System.out.println(" Monto: $" + String.format("%.2f", monto));
            System.out.println(" Código de aprobación: " + generarCodigoAprobacion());
            System.out.println("_____________________________________\n");
        } else {
            System.out.println("\n PAGO RECHAZADO");
            System.out.println("Motivo: Fondos insuficientes o límite excedido\n");
        }
        
        return aprobado;
    }
    
    /**
     * Muestra el resumen antes de confirmar el pago
     */
    public void mostrarResumenPago(double subtotal, double costoEnvio, double total) {
        System.out.println("\n_____________________________________________");
        System.out.println("       RESUMEN DE PAGO                  ");
        System.out.println("_____________________________________________");
        System.out.println("_____________________________________________");
        System.out.println(" Subtotal producto: $" + String.format("%.2f", subtotal));
        System.out.println(" Costo de envío:    $" + String.format("%.2f", costoEnvio));
        System.out.println("_____________________________________________");
        System.out.println(" TOTAL A PAGAR:     $" + String.format("%.2f", total));
        System.out.println("_____________________________________________\n");
    }
    
    /**
     * Solicita y valida los datos de la tarjeta
     */
    public TarjetaCredito solicitarDatosTarjeta(java.util.Scanner scanner) {
        System.out.println("\n_____________________________________________");
        System.out.println("       DATOS DE LA TARJETA              ");
        System.out.println("_____________________________________________\n");
        
        System.out.print(" Número de tarjeta (16 dígitos): ");
        String numero = scanner.nextLine().replaceAll("\\s+", "");
        
        System.out.print(" Nombre del titular: ");
        String titular = scanner.nextLine();
        
        System.out.print(" Fecha de expiración (MM/YY): ");
        String fecha = scanner.nextLine();
        
        System.out.print(" CVV (3-4 dígitos): ");
        String cvv = scanner.nextLine();
        
        return new TarjetaCredito(numero, titular, fecha, cvv);
    }
    
    private String generarCodigoAprobacion() {
        return "AUTH-" + ((int)(Math.random() * 900000) + 100000);
    }
    
    private void simularEspera(int milisegundos) {
        try {
            Thread.sleep(milisegundos);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}