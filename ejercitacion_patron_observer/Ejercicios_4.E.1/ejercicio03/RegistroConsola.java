package observer.ejercicio03;

public class RegistroConsola implements ObservadorAuditoria {
    @Override
    public void registrar(String mensaje) {
        System.out.println("[CONSOLA] " + mensaje);
    }
}
