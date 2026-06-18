package productos;

public class ProductoDigital extends Producto {
    private double tamano;
    private String formato;

    public ProductoDigital(String id, String nombre, double precio, double tamano, String formato) {
        super(id, nombre, precio);
        this.tamano = tamano;
        this.formato = formato;
    }

    @Override
    public String obtenerDetalles() {
        return "Producto Digital -> ID: " + id + " | Nombre: " + nombre + " | Precio: $" + precio + 
               " | Tamaño: " + tamano + " MB | Formato: " + formato;
    }
}