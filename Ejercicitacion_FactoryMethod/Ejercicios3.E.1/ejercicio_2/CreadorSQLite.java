package ejercicio_2;

public class CreadorSQLite extends CreadorConexion {
    @Override
    public ConexionBD crearConexion() {
        return new ConexionSQLite("datos.db");
    }
}
