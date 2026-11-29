package ejercicio_5;

public class ControlComponente {
    private static ControlComponente instancia;
    private boolean disponible;

    private ControlComponente(){
        this.disponible = true;
    }


    public static ControlComponente getInstancia(){
        if(instancia == null){
            instancia = new ControlComponente();
        }
        return instancia;
    }



    public void enviarComando(String comando) {
        if (!disponible) {
            System.out.println("Dispositivo no disponible");
        } else {
            System.out.println("comando: " + comando);
            System.out.println("el comando se mando correctamente");
        }
    }


    public boolean leerEstado(){
        return disponible;
    }


    public void verificarDisponibilidad(){
        String mensaje = (disponible) ? "dispositivo disponible" : "dispositivo no disponible";
        System.out.println(mensaje);
    }



    public void apagar(){
        if(this.disponible){
            this.disponible = false;
            System.out.println("el dispositivo se apago correctamente");
        }else{
            System.out.println("el dispositivo se encuentra apagado");
        }
    }
}
