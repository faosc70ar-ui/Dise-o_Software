package ejercicio_6;

public class GestorTema {
    private static GestorTema instancia;
    private boolean modoClaro;

    private GestorTema(){
        this.modoClaro = true;
    }

    public static GestorTema getInstancia(){
        if(instancia == null){
            instancia = new GestorTema();
        }
        return instancia;
    }


    public void activarClaro(){
            this.modoClaro = true;
    }


    public void activarOscuro(){
            this.modoClaro = false;
    }



    public void mostrarModo(){
        String mensaje = (modoClaro) ? "modo claro" : "modo oscuro";
        System.out.println(mensaje);
    }

}
