package ejercicio_9;

public class ConectorMQTT implements ConectorIoT {
    private ConfiguracionIoT configuracion;
    private boolean conectado;

    public ConectorMQTT(ConfiguracionIoT configuracion) {
        this.configuracion = configuracion;
    }

    @Override
    public void conectar() {
        validarConfiguracion();
        conectado = true;
        System.out.println("MQTT conectado a " + configuracion.getDireccion());
    }

    private void validarConfiguracion() {
        if (configuracion == null || configuracion.getDireccion() == null
                || configuracion.getDireccion().isBlank()
                || configuracion.getCredencial() == null || configuracion.getCredencial().isBlank()) {
            throw new IllegalArgumentException("Faltan dirección o credenciales para MQTT.");
        }
    }

    @Override
    public void desconectar() {
        conectado = false;
        System.out.println("MQTT desconectado.");
    }

    @Override
    public String obtenerProtocolo() {
        return "MQTT";
    }
}
