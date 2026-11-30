package observer.ejercicio04;

public class DepartamentoMarketing implements ObservadorStock {
    @Override
    public void actualizar(String producto, int cantidad) {
        System.out.println("MARKETING: evaluar una promocion para " + producto
                + ". Stock actual: " + cantidad);
    }
}
