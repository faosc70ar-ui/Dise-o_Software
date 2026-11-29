package ejercicio_10;

import java.util.UUID;

public class CreadorArgentina extends CreadorComprobanteFiscal {
    @Override
    protected void validarJurisdiccion(SolicitudFiscal solicitud) {
        if (!"Argentina".equalsIgnoreCase(solicitud.getPais())) {
            throw new IllegalArgumentException("Esta factoría solo emite comprobantes de Argentina.");
        }

        if (solicitud.getIdentificadorFiscal().length() < 8) {
            throw new IllegalArgumentException("El identificador fiscal no es válido.");
        }
    }

    @Override
    protected ComprobanteFiscal crearComprobanteValidado(SolicitudFiscal solicitud) {
        // Código y sello ficticios, solo para practicar el patrón.
        String autorizacion = "AR-" + UUID.randomUUID().toString().substring(0, 8);
        String sello = "SELLO-DEMO-AR";

        return new ComprobanteFiscal("Argentina", autorizacion, sello,
                solicitud.getNombreCliente(), solicitud.getMonto());
    }
}
