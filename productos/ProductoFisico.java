package productos;

public class ProductoFisico extends Producto {
    private double peso;
    private String dimensiones;

    public ProductoFisico(String id, String nombre, double precio, double peso, String dimensiones) {
        super(id, nombre, precio);
        this.peso = peso;
        this.dimensiones = dimensiones;
    }

    @Override
    public String obtenerDetalles() {
        return "Producto Físico -> ID: " + id + " | Nombre: " + nombre + " | Precio: $" + precio + 
               " | Peso: " + peso + " kg | Dimensiones: " + dimensiones;
    }
}