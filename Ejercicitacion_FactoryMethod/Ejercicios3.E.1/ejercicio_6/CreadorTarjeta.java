package ejercicio_6;

public class CreadorTarjeta extends CreadorPago {
    @Override
    protected PasarelaPago crearPasarela() {
        return new PagoTarjeta();
    }

    @Override
    protected double obtenerMontoMinimo() {
        return 100;
    }
}
