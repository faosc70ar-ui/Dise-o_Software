package ejercicio_9;

public class CreadorHTTP extends CreadorConectorIoT {
    @Override
    public ConectorIoT crearConector(ConfiguracionIoT configuracion) {
        return new ConectorHTTP(configuracion);
    }
}
