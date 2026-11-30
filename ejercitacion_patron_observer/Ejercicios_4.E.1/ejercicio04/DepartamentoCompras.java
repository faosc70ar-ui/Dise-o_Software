package observer.ejercicio04;

public class DepartamentoCompras implements ObservadorStock {
    @Override
    public void actualizar(String producto, int cantidad) {
        System.out.println("COMPRAS: solicitar reposicion de " + producto
                + ". Stock actual: " + cantidad);
    }
}
