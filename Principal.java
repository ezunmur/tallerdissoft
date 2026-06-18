import accesodatos.ConexionBaseDatos;
import productos.Producto;
import creacionproductos.FabricaProductos;

import java.util.HashMap;
import java.util.Map;

public class Principal {
    public static void main(String[] args) {
        ConexionBaseDatos conexion1 = ConexionBaseDatos.obtenerInstancia();
        ConexionBaseDatos conexion2 = ConexionBaseDatos.obtenerInstancia();
        
        System.out.println("¿Es la misma instancia de BD?: " + (conexion1 == conexion2)); 
        conexion1.consultar("SELECT * FROM inventario");

        FabricaProductos fabrica = new FabricaProductos();

        Map<String, Object> datosFisico = new HashMap<>();
        datosFisico.put("id", "F01");
        datosFisico.put("nombre", "Monitor Gamer");
        datosFisico.put("precio", 350.00);
        datosFisico.put("peso", 5.4);
        datosFisico.put("dimensiones", "60x40x15 cm");

        Producto p1 = fabrica.crearProducto("FISICO", datosFisico);
        System.out.println(p1.obtenerDetalles());

        Map<String, Object> datosDigital = new HashMap<>();
        datosDigital.put("id", "D01");
        datosDigital.put("nombre", "Software IDE Licencia");
        datosDigital.put("precio", 89.99);
        datosDigital.put("tamano", 1024.0);
        datosDigital.put("formato", "EXE / ISO");

        Producto p2 = fabrica.crearProducto("DIGITAL", datosDigital);
        System.out.println(p2.obtenerDetalles());
    }
}