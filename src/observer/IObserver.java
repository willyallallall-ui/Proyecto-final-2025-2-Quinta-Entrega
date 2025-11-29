/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package observer;

/**
 *
 * @author Willi
 */
import modelo.SolicitudEnvio;

/**
 * Interfaz para los observadores que serán notificados
 * de cambios en las solicitudes de envío
 */
public interface IObserver {
    /**
     * Método que se ejecuta cuando hay una actualización
     * @param solicitud La solicitud que ha cambiado
     */
    void actualizar(SolicitudEnvio solicitud);
}