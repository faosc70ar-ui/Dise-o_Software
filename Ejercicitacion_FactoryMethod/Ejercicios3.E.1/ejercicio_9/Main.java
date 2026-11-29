package ejercicio_9;

public class Main {
    public static void main(String[] args) {
        RegistroFactorias registro = new RegistroFactorias();
        MonitorIoT monitor = new MonitorIoT();

        // Registramos los creadores disponibles.
        registro.registrar("MQTT", new CreadorMQTT());
        registro.registrar("HTTP", new CreadorHTTP());
        registro.registrar("COAP", new CreadorCoAP());

        ConfiguracionIoT configuracion = new ConfiguracionIoT(
                "servidor.local:1883", "credencial-demo"
        );

        String[] protocolos = {"MQTT", "HTTP", "COAP"};

        for (String protocolo : protocolos) {
            try {
                ConectorIoT conector = registro.iniciarConector(protocolo, configuracion);
                monitor.registrarInicio(conector.obtenerProtocolo());
                conector.desconectar();
            } catch (IllegalStateException e) {
                System.out.println(e.getMessage());
            }
        }

        monitor.mostrarMetricas();
    }
}
