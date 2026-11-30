package observer.ejercicio04;

public class Main {
    public static void main(String[] args) {
        Producto producto = new Producto("Teclado", 10, 5);

        producto.suscribir(new DepartamentoCompras());
        producto.suscribir(new DepartamentoMarketing());

        producto.vender(3);
        producto.vender(2);
        producto.vender(1);
    }
}
