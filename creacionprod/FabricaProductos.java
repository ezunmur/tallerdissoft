package creacionproductos;

import productos.Producto;
import productos.ProductoFisico;
import productos.ProductoDigital;
import java.util.Map;

public class FabricaProductos {
    
    public Producto crearProducto(String tipo, Map<String, Object> datos) {
        String id = (String) datos.get("id");
        String nombre = (String) datos.get("nombre");
        double precio = (double) datos.get("precio");

        if (tipo.equalsIgnoreCase("FISICO")) {
            double peso = (double) datos.get("peso");
            String dimensiones = (String) datos.get("dimensiones");
            return new ProductoFisico(id, nombre, precio, peso, dimensiones);
        } else if (tipo.equalsIgnoreCase("DIGITAL")) {
            double tamano = (double) datos.get("tamano");
            String formato = (String) datos.get("formato");
            return new ProductoDigital(id, nombre, precio, tamano, formato);
        }
        
        throw new IllegalArgumentException("Error: Tipo de producto '" + tipo + "' no parametrizado.");
    }
}