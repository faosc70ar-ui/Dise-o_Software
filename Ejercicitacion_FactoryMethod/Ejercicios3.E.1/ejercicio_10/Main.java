package ejercicio_10;

public class Main {
    public static void main(String[] args) {
        RegistroComprobantes registro = new RegistroComprobantes();

        registro.registrar("Argentina", new CreadorArgentina());
        registro.registrar("Chile", new CreadorChile());

        SolicitudFiscal solicitudArgentina = new SolicitudFiscal(
                "Argentina", "20304050607", "Cliente de prueba", 12500
        );

        SolicitudFiscal solicitudChile = new SolicitudFiscal(
                "Chile", "123456789", "Cliente de prueba", 8500
        );

        try {
            System.out.println(registro.emitir(solicitudArgentina));
            System.out.println(registro.emitir(solicitudChile));
        } catch (IllegalArgumentException e) {
            System.out.println("No se pudo emitir: " + e.getMessage());
        }

        // Esta solicitud es inválida porque no contiene identificador fiscal.
        SolicitudFiscal solicitudInvalida = new SolicitudFiscal(
                "Argentina", "", "Cliente sin identificación", 500
        );

        try {
            System.out.println(registro.emitir(solicitudInvalida));
        } catch (IllegalArgumentException e) {
            System.out.println("Solicitud rechazada: " + e.getMessage());
        }
    }
}
