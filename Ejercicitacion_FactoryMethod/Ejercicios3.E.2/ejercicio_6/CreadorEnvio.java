package ejercicio_6;
public abstract class CreadorEnvio {
 public final ServicioEnvio crear(DatosEnvio d){
  if(d==null || d.destino()==null || d.destino().isBlank() || !Double.isFinite(d.peso())
    || d.peso()<=0 || !Double.isFinite(d.distancia()) || d.distancia()<0)
   throw new IllegalArgumentException("Datos de envío inválidos.");
  validarDestino(d); return crearServicio();
 }
 protected void validarDestino(DatosEnvio d){}
 protected abstract ServicioEnvio crearServicio();
}
