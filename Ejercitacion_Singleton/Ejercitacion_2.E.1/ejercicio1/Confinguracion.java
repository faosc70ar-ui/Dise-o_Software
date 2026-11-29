package Ejercicio1;
import java.util.HashMap;

public class Confinguracion {
    private static HashMap<String, String> configuraciones;
    private static Confinguracion instancia;


    private Confinguracion(){
        configuraciones = new HashMap<>();
        configuraciones.put("modo", "oscuro");
        configuraciones.put("idioma", "Español");
        configuraciones.put("resolucion", "1920x1080");
    }



    public static Confinguracion getInstacia(){
        if(instancia == null){
            instancia = new Confinguracion();
        }
        return instancia;
    }


    public void mostrarConfiguracion(String clave){
        System.out.println(configuraciones.get(clave.toLowerCase()));
    }


    public static void mostrarClaves(){
        for( String clave : configuraciones.keySet()){
            System.out.println(clave);
        }
    }
}
