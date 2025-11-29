/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package daoimpl;

/**
 *
 * @author Willi
 */

import dao.GenericDAO;
import modelo.SolicitudEnvio;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Implementación del DAO para SolicitudEnvio
 * Simula una base de datos usando HashMap en memoria
 */
public class SolicitudDAOImpl implements GenericDAO<SolicitudEnvio> {
    
    // Simulación de base de datos con HashMap
    private static Map<Integer, SolicitudEnvio> baseDatos = new HashMap<>();
    
    @Override
    public SolicitudEnvio crear(SolicitudEnvio solicitud) {
        baseDatos.put(solicitud.getId(), solicitud);
        System.out.println(" Solicitud guardada en BD con ID: " + solicitud.getId());
        return solicitud;
    }
    
    @Override
    public SolicitudEnvio obtenerPorId(int id) {
        return baseDatos.get(id);
    }
    
    @Override
    public List<SolicitudEnvio> obtenerTodos() {
        return new ArrayList<>(baseDatos.values());
    }
    
    @Override
    public SolicitudEnvio actualizar(SolicitudEnvio solicitud) {
        if (baseDatos.containsKey(solicitud.getId())) {
            baseDatos.put(solicitud.getId(), solicitud);
            System.out.println(" Solicitud actualizada en BD: " + solicitud.getId());
            return solicitud;
        }
        return null;
    }
    
    @Override
    public boolean eliminar(int id) {
        if (baseDatos.containsKey(id)) {
            baseDatos.remove(id);
            System.out.println("️ Solicitud eliminada de BD: " + id);
            return true;
        }
        return false;
    }
    
    /**
     * Obtiene solicitudes de un cliente específico
     * @param clienteId El ID del cliente
     * @return Lista de solicitudes del cliente
     */
    public List<SolicitudEnvio> obtenerPorCliente(int clienteId) {
        List<SolicitudEnvio> solicitudes = new ArrayList<>();
        for (SolicitudEnvio solicitud : baseDatos.values()) {
            if (solicitud.getClienteId() == clienteId) {
                solicitudes.add(solicitud);
            }
        }
        return solicitudes;
    }
    
    /**
     * Obtiene solicitudes por estado
     * @param estado El estado de las solicitudes
     * @return Lista de solicitudes en ese estado
     */
    public List<SolicitudEnvio> obtenerPorEstado(String estado) {
        List<SolicitudEnvio> solicitudes = new ArrayList<>();
        for (SolicitudEnvio solicitud : baseDatos.values()) {
            if (solicitud.getEstado().equals(estado)) {
                solicitudes.add(solicitud);
            }
        }
        return solicitudes;
    }
    
    /**
     * Obtiene solicitudes por ciudad de origen
     * @param ciudad La ciudad de origen
     * @return Lista de solicitudes desde esa ciudad
     */
    public List<SolicitudEnvio> obtenerPorCiudadOrigen(String ciudad) {
        List<SolicitudEnvio> solicitudes = new ArrayList<>();
        for (SolicitudEnvio solicitud : baseDatos.values()) {
            if (solicitud.getCiudadOrigen().equalsIgnoreCase(ciudad)) {
                solicitudes.add(solicitud);
            }
        }
        return solicitudes;
    }
}
