package ejercicio_2;

public class ConexionSQLite implements ConexionBD {
    private String archivo;

    public ConexionSQLite(String archivo) {
        this.archivo = archivo;
    }

    @Override
    public void ejecutarConsultaPrueba() {
        System.out.println("Probando conexión SQLite: " + archivo);
        System.out.println("Consulta de prueba ejecutada correctamente.");
    }
}
