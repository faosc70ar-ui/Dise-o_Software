package ejercicio_2;

// Define el método de fábrica y una operación que utiliza la conexión.
public abstract class CreadorConexion {
    public abstract ConexionBD crearConexion();

    public void probarConexion() {
        ConexionBD conexion = crearConexion();
        conexion.ejecutarConsultaPrueba();
    }
}
