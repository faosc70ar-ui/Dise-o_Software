package ejercicios.ejercicio10;

public class NotificacionRegulatoria implements RiesgoObserver {
    @Override public String getNombre() { return "Notificación regulatoria"; }
    @Override public void actualizar(Cuenta cuenta, NivelRiesgo anterior, NivelRiesgo nuevo) throws Exception {
        if (nuevo == NivelRiesgo.CRITICO) throw new Exception("No se pudo contactar al organismo regulador");
        System.out.println(getNombre() + ": aviso enviado para cuenta " + cuenta.getIdentificador() + ".");
    }
}
