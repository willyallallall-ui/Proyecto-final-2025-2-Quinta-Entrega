/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
/*
 * Servicio del Catálogo de Productos
 * CASO DE USO 1: Buscar Producto
 */
package servicio;

import modelo.Producto;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * @author Willi
 */
public class CatalogoProductos {
    
    private Map<String, List<Producto>> categorias;
    
    public CatalogoProductos() {
        categorias = new HashMap<>();
        inicializarCatalogo();
    }
    
    private void inicializarCatalogo() {
        // Categoría: Documentos
        List<Producto> documentos = new ArrayList<>();
        documentos.add(new Producto("Sobre de Documentos", "Documentos", 
            "Ideal para envío de documentos importantes", 5000, 0.1, false));
        documentos.add(new Producto("Carpeta de Contratos", "Documentos", 
            "Carpeta reforzada para contratos y documentos legales", 7000, 0.3, false));
        documentos.add(new Producto("Paquete de Certificados", "Documentos", 
            "Envío seguro de certificados y diplomas", 8000, 0.2, true));
        categorias.put("Documentos", documentos);
        
        // Categoría: Paquetes Pequeños
        List<Producto> paquetesPeq = new ArrayList<>();
        paquetesPeq.add(new Producto("Caja Pequeña", "Paquetes Pequeños", 
            "Caja para objetos pequeños (20x20x15 cm)", 12000, 1.0, false));
        paquetesPeq.add(new Producto("Sobre Acolchado", "Paquetes Pequeños", 
            "Sobre con protección para objetos delicados", 10000, 0.5, true));
        paquetesPeq.add(new Producto("Caja de Electrónicos", "Paquetes Pequeños", 
            "Caja especial para dispositivos electrónicos", 15000, 1.5, true));
        categorias.put("Paquetes Pequeños", paquetesPeq);
        
        // Categoría: Paquetes Grandes
        List<Producto> paquetesGrandes = new ArrayList<>();
        paquetesGrandes.add(new Producto("Caja Mediana", "Paquetes Grandes", 
            "Caja para objetos medianos (40x30x30 cm)", 20000, 3.0, false));
        paquetesGrandes.add(new Producto("Caja Grande", "Paquetes Grandes", 
            "Caja para objetos grandes (60x40x40 cm)", 30000, 5.0, false));
        paquetesGrandes.add(new Producto("Paquete Frágil Grande", "Paquetes Grandes", 
            "Embalaje especial para objetos frágiles grandes", 35000, 4.0, true));
        categorias.put("Paquetes Grandes", paquetesGrandes);
    }
    
    public void mostrarCategorias() {
        System.out.println("\n_____________________________________");
        System.out.println("       CATEGORÍAS DE PRODUCTOS        ");
        System.out.println("_____________________________________\n");
        
        int i = 1;
        for (String categoria : categorias.keySet()) {
            System.out.println(i + ".  " + categoria + 
                " (" + categorias.get(categoria).size() + " productos)");
            i++;
        }
    }
    
    public List<String> obtenerNombresCategorias() {
        return new ArrayList<>(categorias.keySet());
    }
    
    public void mostrarProductosPorCategoria(String categoria) {
        List<Producto> productos = categorias.get(categoria);
        
        if (productos == null || productos.isEmpty()) {
            System.out.println("\n❌ No hay productos en esta categoría.\n");
            return;
        }
        
        System.out.println("\n_____________________________________");
        System.out.println("       PRODUCTOS: " + categoria + "      ");
        System.out.println("_____________________________________");
        
        for (int i = 0; i < productos.size(); i++) {
            System.out.println("\n[" + (i + 1) + "]");
            productos.get(i).mostrarDetalles();
        }
    }
    
    public Producto obtenerProducto(String categoria, int indice) {
        List<Producto> productos = categorias.get(categoria);
        if (productos != null && indice >= 0 && indice < productos.size()) {
            return productos.get(indice);
        }
        return null;
    }
    
    public List<Producto> buscarProductosPorNombre(String nombre) {
        List<Producto> resultados = new ArrayList<>();
        for (List<Producto> productos : categorias.values()) {
            for (Producto p : productos) {
                if (p.getNombre().toLowerCase().contains(nombre.toLowerCase())) {
                    resultados.add(p);
                }
            }
        }
        return resultados;
    }
}