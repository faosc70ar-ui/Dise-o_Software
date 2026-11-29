package ejercicio_3;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Login {
    private static Login instancia;

    private Login(){
    }

    public static Login getInstancia(){
        if(instancia == null){
            instancia = new Login();
        }
        return instancia;
    }

    private String fechaActual(){
        var fechaActual = LocalDateTime.now();
        DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
        String fechaFormateada = fechaActual.format(formato);
        return fechaFormateada;
    }


    private void registrar(String nivel, String mensaje){
        System.out.printf("[%s] [%s] %s%n", fechaActual(), nivel, mensaje);
    }



    //estas son las funciones de
    public void registrarInfo(String mensaje){
        registrar("INFO", mensaje);
    }

    public void registrarAdvertencia(String mensaje){
        registrar("ADVERTENCIA", mensaje);
    }



    public void registrarError(String mensaje) {
        registrar("ERROR", mensaje);
    }


}
