package accesodatos;

public class ConexionBaseDatos {
    private static volatile ConexionBaseDatos instancia;

    private ConexionBaseDatos() {
        System.out.println("Inicializando canal único de conexión a la Base de Datos Central.");
    }

    public static ConexionBaseDatos obtenerInstancia() {
        if (instancia == null) {
            synchronized (ConexionBaseDatos.class) {
                if (instancia == null) {
                    instancia = new ConexionBaseDatos();
                }
            }
        }
        return instancia;
    }

    public Object consultar(String sql) {
        System.out.println("Ejecutando consulta SQL: " + sql);
        return "DataSet obtenido de la base de datos central.";
    }

    public void actualizar(String sql) {
        System.out.println("Ejecutando actualización SQL: " + sql);
    }
}