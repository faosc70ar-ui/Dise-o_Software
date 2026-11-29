package ejercicio_6;

public class CreadorTransferencia extends CreadorPago {
    @Override
    protected PasarelaPago crearPasarela() {
        return new PagoTransferencia();
    }

    @Override
    protected double obtenerMontoMinimo() {
        return 1;
    }
}
