package ejercicio_10;

public abstract class CreadorComprobanteFiscal {
    protected abstract void validarJurisdiccion(SolicitudFiscal solicitud);

    protected abstract ComprobanteFiscal crearComprobanteValidado(SolicitudFiscal solicitud);

    // El método final obliga a validar antes de crear el comprobante.
    public final ComprobanteFiscal emitir(SolicitudFiscal solicitud) {
        validarDatosComunes(solicitud);
        validarJurisdiccion(solicitud);

        return crearComprobanteValidado(solicitud);
    }

    private void validarDatosComunes(SolicitudFiscal solicitud) {
        if (solicitud == null) {
            throw new IllegalArgumentException("La solicitud no puede ser null.");
        }

        if (solicitud.getPais() == null || solicitud.getPais().isBlank()) {
            throw new IllegalArgumentException("El país es obligatorio.");
        }

        if (solicitud.getIdentificadorFiscal() == null
                || solicitud.getIdentificadorFiscal().isBlank()) {
            throw new IllegalArgumentException("El identificador fiscal es obligatorio.");
        }

        if (solicitud.getNombreCliente() == null || solicitud.getNombreCliente().isBlank()) {
            throw new IllegalArgumentException("El nombre del cliente es obligatorio.");
        }

        if (solicitud.getMonto() <= 0) {
            throw new IllegalArgumentException("El monto debe ser mayor que cero.");
        }
    }
}
