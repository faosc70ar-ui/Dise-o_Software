package ejercicio_2;

public class BaseDatoConexion {
    //atributos:
    private static BaseDatoConexion instance;
    private boolean conectado;
    private String nombreConexion;

    private BaseDatoConexion(){
        this.nombreConexion = "jdbc:mysql://localhost:3306/mi_bd";
        conexion();
    }
//creamos el metodo que permite crear y comprobar si la instancia esta creada o no:
    public static BaseDatoConexion getInstance(){
        if(instance == null){
            instance = new BaseDatoConexion();
        }
        return instance;
    }

    //metodo que simula la conexion a una base de datos:
    public void conexion(){
        for (int i = 0; i <= 100; i++) {
            String puntos = ".".repeat((i / 10) % 4);
            System.out.print("\rEstableciendo conexion a base de datos" + puntos + " " + i + "%");

            try {
                Thread.sleep(50);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
        this.conectado = true;
        System.out.println("\n¡la conexion se establecio correctamente!");
    }


//este metodo simula la desconexion de la base de datos:
    public void desconectar(){
        for (int i = 0; i <= 100; i++) {

            String puntos = ".".repeat((i / 10) % 4);

            System.out.print("\rDesconectando la base de datos" + puntos + " ");

            try {
                Thread.sleep(40);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
        this.conectado = false;
       System.out.println("\n¡se desconecto la base correctamente!");
    }

/*
   en este metodo hacemos una simulacion de una consulta a la base de dats recibiendo por parametros la consulta
   (tambien inclui la la caracteristica que si la base no esta conectada lanzara una excep-
   cion que indique que la conexion no esta establecida)
 */
    public void ejecutarQuery(String consulta){
        if(!conectado){
            throw new ErrorConexionException();
        }else{
            System.out.println("Ejecutando consulta...");
            System.out.println("consultad sql: " + consulta);
            System.out.println("conexion utilizada: " + nombreConexion);
            System.out.println("la consulta se ejecuto correctamente");
        }
    }


/*
   en este metodo simulamos la actualizacion de alguna informacion en especifico en la base
   la cual esa actualizacion de dato el metodo lo recibe como parametro.
   (aca tambien implemente la misma excepcion mencionada en el metodo ejecutarQuery)
 */
    public void ejecutarUpdate(String update) {
        if(!conectado){
            throw new ErrorConexionException();
        }else{
            System.out.println("Ejecutando actualizacion...");
            System.out.println("consultad sql: " + update);
            System.out.println("conexion utilizada: " + nombreConexion);
            System.out.println("Actualizacion ejecutada correctamente.");
            System.out.println("filas afectadas: 1");
        }
    }


    /*
      este metodo muestra el estado de la conxion:
      si esta conectado es tru y si no esta conectado es false
     */

    public void estaConectado(){
        System.out.println("conectado = " + this.conectado);
    }

}
