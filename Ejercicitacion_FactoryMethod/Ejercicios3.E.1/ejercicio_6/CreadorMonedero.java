package ejercicio_6;

public class CreadorMonedero extends CreadorPago {
    @Override
    protected PasarelaPago crearPasarela() {
        return new PagoMonedero();
    }

    @Override
    protected double obtenerMontoMinimo() {
        return 10;
    }
}
