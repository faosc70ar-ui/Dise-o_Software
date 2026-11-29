package ejercicio_9;

public class CreadorCoAP extends CreadorConectorIoT {
    @Override
    public ConectorIoT crearConector(ConfiguracionIoT configuracion) {
        return new ConectorCoAP(configuracion);
    }
}
