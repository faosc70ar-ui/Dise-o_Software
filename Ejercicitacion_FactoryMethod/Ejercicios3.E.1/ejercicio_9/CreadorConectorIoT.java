package ejercicio_9;

public abstract class CreadorConectorIoT {
    public abstract ConectorIoT crearConector(ConfiguracionIoT configuracion);

    public ConectorIoT iniciarConector(ConfiguracionIoT configuracion) {
        ConectorIoT conector = crearConector(configuracion);
        conector.conectar();
        return conector;
    }
}
