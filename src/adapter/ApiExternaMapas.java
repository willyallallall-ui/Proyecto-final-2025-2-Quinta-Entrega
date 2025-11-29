/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package adapter;

/**
 *
 * @author Willi
 */
import java.util.HashMap;
import java.util.Map;

/**
 * Simula un API externa de mapas (como Google Maps)
 * Esta clase NO se puede modificar (viene de un servicio externo)
 * Tiene métodos con nombres y parámetros diferentes a lo que necesitamos
 */
public class ApiExternaMapas {
    
    // Simulación de base de datos de distancias entre ciudades
    private static Map<String, Double> distancias = new HashMap<>();
    
    static {
        // Distancias entre ciudades colombianas principales (en km)
        distancias.put("BOGOTA-MEDELLIN", 415.0);
        distancias.put("BOGOTA-CALI", 465.0);
        distancias.put("BOGOTA-BARRANQUILLA", 993.0);
        distancias.put("BOGOTA-CARTAGENA", 1056.0);
        distancias.put("MEDELLIN-CALI", 424.0);
        distancias.put("MEDELLIN-BARRANQUILLA", 707.0);
        distancias.put("CALI-BARRANQUILLA", 1090.0);
        distancias.put("BARRANQUILLA-CARTAGENA", 120.0);
        distancias.put("BOGOTA-BUCARAMANGA", 396.0);
        distancias.put("MEDELLIN-BUCARAMANGA", 463.0);
    }
    
    /**
     * Método del API externo - Calcula distancia
     * Nota: Usa un formato diferente al que necesitamos
     */
    public double obtenerDistanciaEnKilometros(String puntoA, String puntoB) {
        String clave1 = (puntoA + "-" + puntoB).toUpperCase();
        String clave2 = (puntoB + "-" + puntoA).toUpperCase();
        
        if (distancias.containsKey(clave1)) {
            return distancias.get(clave1);
        } else if (distancias.containsKey(clave2)) {
            return distancias.get(clave2);
        }
        
        // Si no existe, retorna una distancia promedio
        return 300.0;
    }
    
    /**
     * Método del API externo - Calcula duración del viaje
     * Nota: Retorna en minutos, no en horas
     */
    public int obtenerDuracionViajeEnMinutos(String puntoA, String puntoB) {
        double distancia = obtenerDistanciaEnKilometros(puntoA, puntoB);
        // Asume velocidad promedio de 70 km/h
        return (int) ((distancia / 70.0) * 60);
    }
    
    /**
     * Método del API externo - Obtiene coordenadas (simulación)
     */
    public String obtenerCoordenadasGPS(String ciudad) {
        // Simulación de coordenadas
        switch (ciudad.toUpperCase()) {
            case "BOGOTA":
                return "4.7110,-74.0721";
            case "MEDELLIN":
                return "6.2476,-75.5658";
            case "CALI":
                return "3.4516,-76.5320";
            case "BARRANQUILLA":
                return "10.9685,-74.7813";
            case "CARTAGENA":
                return "10.3910,-75.4794";
            default:
                return "0.0000,0.0000";
        }
    }
}