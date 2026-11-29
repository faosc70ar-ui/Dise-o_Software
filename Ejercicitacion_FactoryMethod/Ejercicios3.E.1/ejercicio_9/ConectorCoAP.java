package ejercicio_9;

public class ConectorCoAP implements ConectorIoT {
    private ConfiguracionIoT configuracion;
    private boolean conectado;

    public ConectorCoAP(ConfiguracionIoT configuracion) {
        this.configuracion = configuracion;
    }

    @Override
    public void conectar() {
        validarConfiguracion();
        conectado = true;
        System.out.println("CoAP conectado a " + configuracion.getDireccion());
    }

    private void validarConfiguracion() {
        if (configuracion == null || configuracion.getDireccion() == null
                || configuracion.getDireccion().isBlank()
                || configuracion.getCredencial() == null || configuracion.getCredencial().isBlank()) {
            throw new IllegalArgumentException("Faltan dirección o credenciales para CoAP.");
        }
    }

    @Override
    public void desconectar() {
        conectado = false;
        System.out.println("CoAP desconectado.");
    }

    @Override
    public String obtenerProtocolo() {
        return "CoAP";
    }
}
