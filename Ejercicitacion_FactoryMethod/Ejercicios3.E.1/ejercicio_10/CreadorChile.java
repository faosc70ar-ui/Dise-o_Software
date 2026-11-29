package ejercicio_10;

import java.util.UUID;

public class CreadorChile extends CreadorComprobanteFiscal {
    @Override
    protected void validarJurisdiccion(SolicitudFiscal solicitud) {
        if (!"Chile".equalsIgnoreCase(solicitud.getPais())) {
            throw new IllegalArgumentException("Esta factoría solo emite comprobantes de Chile.");
        }

        if (solicitud.getIdentificadorFiscal().length() < 6) {
            throw new IllegalArgumentException("El identificador fiscal no es válido.");
        }
    }

    @Override
    protected ComprobanteFiscal crearComprobanteValidado(SolicitudFiscal solicitud) {
        // Código y sello ficticios, solo para practicar el patrón.
        String autorizacion = "CL-" + UUID.randomUUID().toString().substring(0, 8);
        String sello = "SELLO-DEMO-CL";

        return new ComprobanteFiscal("Chile", autorizacion, sello,
                solicitud.getNombreCliente(), solicitud.getMonto());
    }
}
