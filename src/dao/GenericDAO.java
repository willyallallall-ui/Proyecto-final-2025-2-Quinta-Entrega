/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

/**
 *
 * @author Willi
 */
import java.util.List;

/**
 * Interfaz genérica para operaciones CRUD
 * @param <T> El tipo de entidad a manejar
 */
public interface GenericDAO<T> {
    
    /**
     * Crea o guarda una nueva entidad
     * @param entidad La entidad a guardar
     * @return La entidad guardada
     */
    T crear(T entidad);
    
    /**
     * Obtiene una entidad por su ID
     * @param id El identificador de la entidad
     * @return La entidad encontrada o null si no existe
     */
    T obtenerPorId(int id);
    
    /**
     * Obtiene todas las entidades
     * @return Lista con todas las entidades
     */
    List<T> obtenerTodos();
    
    /**
     * Actualiza una entidad existente
     * @param entidad La entidad con los datos actualizados
     * @return La entidad actualizada
     */
    T actualizar(T entidad);
    
    /**
     * Elimina una entidad por su ID
     * @param id El identificador de la entidad a eliminar
     * @return true si se eliminó, false si no existía
     */
    boolean eliminar(int id);
}
