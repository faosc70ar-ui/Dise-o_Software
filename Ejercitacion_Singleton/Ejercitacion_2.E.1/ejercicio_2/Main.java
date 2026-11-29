package ejercicio_2;

public class Main {
    static void main() {

        // aca instanciamos las dos conexiones con el metodo statico de getInstancia:
        BaseDatoConexion conexion1 =  BaseDatoConexion.getInstance();
        BaseDatoConexion conexion2 = BaseDatoConexion.getInstance();


        try{

            //trabajamos con las dos variable que es conexion 1 y conexion 2 usando sus respectivos metodos:
            System.out.println("conexion 1:\n");
            conexion1.estaConectado();
            conexion1.ejecutarUpdate("INSERT INTO usuarios (nombre, email) VALUES ('Axel', 'axel@gmail.com');");
            System.out.println("____________________________________________________");
            conexion1.ejecutarQuery("SELECT * FROM usuarios;");
            System.out.println("____________________________________________________");
            conexion1.desconectar();
            System.out.println("____________________________________________________");
            conexion2.estaConectado();


            System.out.println("conexion 2:");
            conexion2.estaConectado();
            conexion2.ejecutarUpdate("INSERT INTO usuarios (nombre, email) VALUES ('Juan', 'juan78@gmail.com');");
            System.out.println("____________________________________________________");
            conexion2.ejecutarQuery("SELECT * FROM usuarios;");
            System.out.println("____________________________________________________");
            System.out.println("____________________________________________________");
            conexion2.estaConectado();
        }catch (ErrorConexionException e){
            System.out.println(e.getMessage());
        }finally {
            System.out.println("____________________________________________________");
            comparacionConexion(conexion1, conexion2);
        }
    }

    /*
       este metodo lo cree para comparar de dos formas la primera forma es usando el ==
        y la segunda forma es mostrado la direccion de memoria de las dos variables para
        identificar que las dos variables comparten la misma instancia lo cual esto nos permite
        que cumplamos el objetivo de singleton el cual consiste en que todas las variables, modulos,
        etc trabajen con una unica instancia.
     */
    public static void comparacionConexion(BaseDatoConexion conexion1, BaseDatoConexion conexion2){
        System.out.println("Misma instancia: " + (conexion1 == conexion2));
        System.out.println("Direccion conexion 1: " + conexion1);
        System.out.println("Direccion conexion 2: " + conexion2);
    }
}