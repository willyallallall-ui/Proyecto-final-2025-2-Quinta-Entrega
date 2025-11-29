/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package observer;

/**
 *
 * @author Willi
 */
/**
 * Interfaz para los sujetos observables
 * Permite suscribir y notificar a los observadores
 */
public interface ISujeto {
    /**
     * Suscribe un observador para recibir notificaciones
     * @param observer El observador a suscribir
     */
    void suscribir(IObserver observer);
    
    /**
     * Desuscribe un observador
     * @param observer El observador a desuscribir
     */
    void desuscribir(IObserver observer);
    
    /**
     * Notifica a todos los observadores suscritos
     */
    void notificar();
}
