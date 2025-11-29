/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

/**
 *
 * @author Willi
 */
import adapter.IServicioRutas;
import adapter.AdaptadorGeolocalizacion;
import modelo.SolicitudEnvio;

/**
 * Controlador que maneja la lógica de negocio de los envíos
 * Usa el patrón Adapter para calcular rutas y costos
 */
public class ControladorEnvio {
    
    // Usa la interfaz, no la implementación concreta
    private IServicioRutas servicioRutas;
    
    public ControladorEnvio() {
        // Aquí es donde usamos el Adapter
        this.servicioRutas = new AdaptadorGeolocalizacion();
    }
    
    /**
     * Cotiza un envío (Caso de Uso 1: Buscar Producto/Cotización)
     */
    public CotizacionEnvio cotizarEnvio(String origen, String destino, 
                                        String tipoProducto, double valorDeclarado) {
        
        System.out.println("\n COTIZANDO ENVÍO...");
        System.out.println("___________________________________________");
        
        // Usar el Adapter para obtener información
        double distancia = servicioRutas.calcularDistancia(origen, destino);
        double tiempoEstimado = servicioRutas.calcularTiempoEstimado(origen, destino);
        double costoEnvio = servicioRutas.calcularCostoEnvio(distancia, tipoProducto, valorDeclarado);
        
        // Crear objeto de cotización
        CotizacionEnvio cotizacion = new CotizacionEnvio(
            origen, destino, distancia, tiempoEstimado, costoEnvio, tipoProducto
        );
        
        return cotizacion;
    }
    
    /**
     * Actualiza el costo de una solicitud existente
     */
    public void actualizarCostoSolicitud(SolicitudEnvio solicitud) {
        double distancia = servicioRutas.calcularDistancia(
            solicitud.getCiudadOrigen(), 
            solicitud.getCiudadDestino()
        );
        
        double costo = servicioRutas.calcularCostoEnvio(
            distancia, 
            solicitud.getTipoProducto(), 
            solicitud.getValorDeclarado()
        );
        
        solicitud.setCostoEnvio(costo);
        System.out.println(" Costo actualizado: $" + String.format("%.2f", costo));
    }
    
    /**
     * Obtiene información detallada de la ruta
     */
    public String obtenerDetalleRuta(String origen, String destino) {
        // Si necesitamos funcionalidad específica del adaptador
        if (servicioRutas instanceof AdaptadorGeolocalizacion) {
            AdaptadorGeolocalizacion adaptador = (AdaptadorGeolocalizacion) servicioRutas;
            return adaptador.obtenerInformacionRuta(origen, destino);
        }
        return "Información no disponible";
    }
    
    /**
     * Clase interna para representar una cotización
     */
    public static class CotizacionEnvio {
        private String origen;
        private String destino;
        private double distancia;
        private double tiempoEstimado;
        private double costoEnvio;
        private String tipoProducto;
        
        public CotizacionEnvio(String origen, String destino, double distancia, 
                              double tiempoEstimado, double costoEnvio, String tipoProducto) {
            this.origen = origen;
            this.destino = destino;
            this.distancia = distancia;
            this.tiempoEstimado = tiempoEstimado;
            this.costoEnvio = costoEnvio;
            this.tipoProducto = tipoProducto;
        }
        
        public void mostrar() {
            System.out.println("\n___________________________________________");
            System.out.println("         COTIZACIÓN DE ENVÍO                  ");
            System.out.println("___________________________________________");
            System.out.println(" Tipo: " + tipoProducto);
            System.out.println(" Ruta: " + origen + " → " + destino);
            System.out.println(" Distancia: " + distancia + " km");
            System.out.println("️ Tiempo estimado: " + String.format("%.2f", tiempoEstimado) + " horas");
            System.out.println(" Costo de envío: $" + String.format("%.2f", costoEnvio));
            System.out.println("___________________________________________\n");
        }
        
        // Getters
        public double getCostoEnvio() { return costoEnvio; }
        public double getDistancia() { return distancia; }
        public double getTiempoEstimado() { return tiempoEstimado; }
    }
}