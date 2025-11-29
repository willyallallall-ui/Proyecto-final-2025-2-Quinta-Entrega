/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package adapter;

/**
 *
 * @author Willi
 */
/**
 * Interfaz que define lo que nuestro sistema necesita
 * para calcular rutas y costos de envío
 */
public interface IServicioRutas {
    
    /**
     * Calcula la distancia entre dos ciudades
     * @param origen Ciudad de origen
     * @param destino Ciudad de destino
     * @return Distancia en kilómetros
     */
    double calcularDistancia(String origen, String destino);
    
    /**
     * Calcula el tiempo estimado de entrega
     * @param origen Ciudad de origen
     * @param destino Ciudad de destino
     * @return Tiempo estimado en horas
     */
    double calcularTiempoEstimado(String origen, String destino);
    
    /**
     * Calcula el costo de envío según la distancia
     * @param distancia Distancia en kilómetros
     * @param tipoProducto "Documentos" o "Paquetes"
     * @param valorDeclarado Valor del producto
     * @return Costo del envío
     */
    double calcularCostoEnvio(double distancia, String tipoProducto, double valorDeclarado);
}