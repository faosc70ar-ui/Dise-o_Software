package ejercicio_9;

public class ConectorHTTP implements ConectorIoT {
    private ConfiguracionIoT configuracion;
    private boolean conectado;

    public ConectorHTTP(ConfiguracionIoT configuracion) {
        this.configuracion = configuracion;
    }

    @Override
    public void conectar() {
        validarConfiguracion();
        conectado = true;
        System.out.println("HTTP conectado a " + configuracion.getDireccion());
    }

    private void validarConfiguracion() {
        if (configuracion == null || configuracion.getDireccion() == null
                || configuracion.getDireccion().isBlank()
                || configuracion.getCredencial() == null || configuracion.getCredencial().isBlank()) {
            throw new IllegalArgumentException("Faltan dirección o credenciales para HTTP.");
        }
    }

    @Override
    public void desconectar() {
        conectado = false;
        System.out.println("HTTP desconectado.");
    }

    @Override
    public String obtenerProtocolo() {
        return "HTTP";
    }
}
