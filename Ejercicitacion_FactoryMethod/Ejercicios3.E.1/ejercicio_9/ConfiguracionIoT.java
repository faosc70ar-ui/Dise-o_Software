package ejercicio_9;

public class ConfiguracionIoT {
    private String direccion;
    private String credencial;

    public ConfiguracionIoT(String direccion, String credencial) {
        this.direccion = direccion;
        this.credencial = credencial;
    }

    public String getDireccion() {
        return direccion;
    }

    public String getCredencial() {
        return credencial;
    }
}
