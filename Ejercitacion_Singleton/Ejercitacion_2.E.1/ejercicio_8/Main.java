package ejercicio_8;

public class Main {

    public static void main(String[] args) {

        // Se obtiene la instancia única de la pasarela.
        PasarelaPagoSingleton pasarela1 = PasarelaPagoSingleton.getInstance();

        // Se vuelve a solicitar la instancia para comprobar que es la misma.
        PasarelaPagoSingleton pasarela2 = PasarelaPagoSingleton.getInstance();

        // Se inyecta la pasarela en el servicio mediante su constructor.
        ServicioCompra servicioCompra = new ServicioCompra(pasarela1);

        System.out.println("¿Es la misma instancia? " + (pasarela1 == pasarela2));
        System.out.println("----------------------------------------");

        // Se ejecuta una compra utilizando la pasarela Singleton.
        servicioCompra.realizarCompra(25000);

        System.out.println("----------------------------------------");

        // Se crea un servicio con una pasarela simulada para demostrar el desacoplamiento.
        ServicioCompra servicioPrueba = new ServicioCompra(new PasarelaPagoSimulada());

        // Se ejecuta una compra sin utilizar la pasarela real.
        servicioPrueba.realizarCompra(15000);
    }
}
