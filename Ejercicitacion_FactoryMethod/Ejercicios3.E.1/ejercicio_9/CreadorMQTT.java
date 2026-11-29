package ejercicio_9;

public class CreadorMQTT extends CreadorConectorIoT {
    @Override
    public ConectorIoT crearConector(ConfiguracionIoT configuracion) {
        return new ConectorMQTT(configuracion);
    }
}
