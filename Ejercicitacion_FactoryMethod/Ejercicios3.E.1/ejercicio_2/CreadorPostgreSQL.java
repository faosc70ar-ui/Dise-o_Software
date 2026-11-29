package ejercicio_2;

public class CreadorPostgreSQL extends CreadorConexion {
    @Override
    public ConexionBD crearConexion() {
        return new ConexionPostgreSQL("localhost:5432", "tienda");
    }
}
