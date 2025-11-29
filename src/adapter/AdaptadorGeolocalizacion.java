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
 * Adaptador que traduce entre nuestro sistema y el API externo
 * Implementa la interfaz que necesitamos (IServicioRutas)
 * y usa internamente el API externo (ApiExternaMapas)
 */
public class AdaptadorGeolocalizacion implements IServicioRutas {
    
    // Referencia al servicio externo (Adaptee)
    private ApiExternaMapas apiExterna;
    
    public AdaptadorGeolocalizacion() {
        this.apiExterna = new ApiExternaMapas();
    }
    
    @Override
    public double calcularDistancia(String origen, String destino) {
        // Traducimos la llamada a nuestro sistema al formato del API externo
        System.out.println(" [ADAPTER] Consultando distancia en API externa...");
        double distancia = apiExterna.obtenerDistanciaEnKilometros(origen, destino);
        System.out.println(" [ADAPTER] Distancia obtenida: " + distancia + " km");
        return distancia;
    }
    
    @Override
    public double calcularTiempoEstimado(String origen, String destino) {
        // El API externo retorna minutos, nosotros necesitamos horas
        System.out.println(" [ADAPTER] Consultando tiempo en API externa...");
        int minutos = apiExterna.obtenerDuracionViajeEnMinutos(origen, destino);
        double horas = minutos / 60.0;
        System.out.println("️ [ADAPTER] Tiempo estimado: " + String.format("%.2f", horas) + " horas");
        return horas;
    }
    
    @Override
    public double calcularCostoEnvio(double distancia, String tipoProducto, double valorDeclarado) {
        System.out.println(" [ADAPTER] Calculando costo de envío...");
        
        // Lógica de cálculo de costo
        double costoBase = 0;
        
        // Costo según tipo de producto
        if (tipoProducto.equals("Documentos")) {
            costoBase = 5000; // Costo base para documentos
        } else {
            costoBase = 10000; // Costo base para paquetes
        }
        
        // Costo adicional por kilómetro
        double costoPorKm = tipoProducto.equals("Documentos") ? 50 : 100;
        double costoDistancia = distancia * costoPorKm;
        
        // Seguro (1% del valor declarado)
        double seguro = valorDeclarado * 0.01;
        
        // Costo total
        double costoTotal = costoBase + costoDistancia + seguro;
        
        System.out.println(" [ADAPTER] Costo calculado: $" + String.format("%.2f", costoTotal));
        return costoTotal;
    }
    
    /**
     * Método adicional para obtener información completa de la ruta
     */
    public String obtenerInformacionRuta(String origen, String destino) {
        String coordOrigen = apiExterna.obtenerCoordenadasGPS(origen);
        String coordDestino = apiExterna.obtenerCoordenadasGPS(destino);
        double distancia = calcularDistancia(origen, destino);
        double tiempo = calcularTiempoEstimado(origen, destino);
        
        StringBuilder info = new StringBuilder();
        info.append("\n___________________________________________\n");
        info.append("║         INFORMACIÓN DE RUTA                  ║\n");
        info.append("___________________________________________\n");
        info.append(" Origen: ").append(origen).append(" (").append(coordOrigen).append(")\n");
        info.append(" Destino: ").append(destino).append(" (").append(coordDestino).append(")\n");
        info.append(" Distancia: ").append(distancia).append(" km\n");
        info.append("️ Tiempo estimado: ").append(String.format("%.2f", tiempo)).append(" horas\n");
        info.append("___________________________________________\n");
        
        return info.toString();
    }
}
