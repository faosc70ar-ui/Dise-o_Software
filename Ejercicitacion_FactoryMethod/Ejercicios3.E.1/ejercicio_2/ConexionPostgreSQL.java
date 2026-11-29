package ejercicio_2;

public class ConexionPostgreSQL implements ConexionBD {
    private String servidor;
    private String nombreBaseDatos;

    public ConexionPostgreSQL(String servidor, String nombreBaseDatos) {
        this.servidor = servidor;
        this.nombreBaseDatos = nombreBaseDatos;
    }

    @Override
    public void ejecutarConsultaPrueba() {
        System.out.println("Probando conexión PostgreSQL: " + servidor + "/" + nombreBaseDatos);
        System.out.println("Consulta de prueba ejecutada correctamente.");
    }
}
