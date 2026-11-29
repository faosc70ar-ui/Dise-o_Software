package ejercicio_7;

public abstract class CreadorInterfaz {
    public abstract InterfazGrafica crearInterfaz();

    public void construirPantalla() {
        InterfazGrafica interfaz = crearInterfaz();

        interfaz.mostrarBoton();
        interfaz.mostrarCampoTexto();
        interfaz.ejecutarInteraccion();
    }
}
