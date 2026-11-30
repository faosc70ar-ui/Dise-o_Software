package ejercicios.ejercicio6;

public class TablaConversion implements CotizacionObserver {
    @Override public void actualizar(Cotizacion c) {
        System.out.printf("Tabla: 1 %s equivale a %.2f unidades de moneda local.%n", c.getDivisa(), c.getValor());
    }
}
