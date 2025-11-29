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
import modelo.ClienteRemitente;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Implementación del DAO para ClienteRemitente
 * Simula una base de datos usando HashMap en memoria
 */
public class ClienteDAOImpl implements GenericDAO<ClienteRemitente> {
    
    // Simulación de base de datos con HashMap
    private static Map<Integer, ClienteRemitente> baseDatos = new HashMap<>();
    
    @Override
    public ClienteRemitente crear(ClienteRemitente cliente) {
        baseDatos.put(cliente.getId(), cliente);
        System.out.println(" Cliente guardado en BD con ID: " + cliente.getId());
        return cliente;
    }
    
    @Override
    public ClienteRemitente obtenerPorId(int id) {
        return baseDatos.get(id);
    }
    
    @Override
    public List<ClienteRemitente> obtenerTodos() {
        return new ArrayList<>(baseDatos.values());
    }
    
    @Override
    public ClienteRemitente actualizar(ClienteRemitente cliente) {
        if (baseDatos.containsKey(cliente.getId())) {
            baseDatos.put(cliente.getId(), cliente);
            System.out.println(" Cliente actualizado en BD: " + cliente.getId());
            return cliente;
        }
        return null;
    }
    
    @Override
    public boolean eliminar(int id) {
        if (baseDatos.containsKey(id)) {
            baseDatos.remove(id);
            System.out.println("️ Cliente eliminado de BD: " + id);
            return true;
        }
        return false;
    }
    
    /**
     * Busca un cliente por cédula
     * @param cedula La cédula del cliente
     * @return El cliente encontrado o null
     */
    public ClienteRemitente buscarPorCedula(String cedula) {
        for (ClienteRemitente cliente : baseDatos.values()) {
            if (cliente.getCedula().equals(cedula)) {
                return cliente;
            }
        }
        return null;
    }
    
    /**
     * Obtiene clientes por agencia suscrita
     * @param agencia El nombre de la agencia
     * @return Lista de clientes de esa agencia
     */
    public List<ClienteRemitente> obtenerPorAgencia(String agencia) {
        List<ClienteRemitente> clientes = new ArrayList<>();
        for (ClienteRemitente cliente : baseDatos.values()) {
            if (cliente.getAgenciaSuscrita().equals(agencia)) {
                clientes.add(cliente);
            }
        }
        return clientes;
    }
}
