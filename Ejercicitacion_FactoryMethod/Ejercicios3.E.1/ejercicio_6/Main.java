package ejercicio_6;

public class Main{
    public static void main(String[] args) {
        CreadorPago creador = new CreadorTarjeta();
        System.out.println(creador.procesarPago(1500));

        creador = new CreadorTransferencia();
        System.out.println(creador.procesarPago(800));

        creador = new CreadorMonedero();
        System.out.println(creador.procesarPago(500));
    }
}
