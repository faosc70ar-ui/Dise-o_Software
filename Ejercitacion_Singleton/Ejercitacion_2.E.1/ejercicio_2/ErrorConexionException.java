package ejercicio_2;
/*
    este es la exepcion personalizada es para que cuando se haga una consulta y
    no estemos conectados a la base lanze un error indicando o adviertiendo al
    ususario que no eta concestado a la base de datos.
 */

public class ErrorConexionException extends RuntimeException {
    public ErrorConexionException() {
        super("Error de conexion(no estas conectado a la base de datos)");
    }

    public ErrorConexionException(String mensaje){
      super(mensaje);
    }
}

