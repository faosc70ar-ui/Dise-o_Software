package ejercicio_6;
public class CreadorExpreso extends CreadorEnvio {
 protected void validarDestino(DatosEnvio d){if(!d.admiteExpreso())throw new IllegalArgumentException("Destino sin servicio expreso.");}
 protected ServicioEnvio crearServicio(){return new Expreso();}
}
