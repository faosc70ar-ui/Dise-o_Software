package ejercicio_4;
public abstract class CreadorComprobante {
 public final Generador crear(DatosFactura d){
  if(d==null || d.getCliente()==null || d.getCliente().isBlank()
    || !Double.isFinite(d.getSubtotal()) || d.getSubtotal()<=0
    || !Double.isFinite(d.getImpuesto()) || d.getImpuesto()<0 || d.getImpuesto()>100)
   throw new IllegalArgumentException("Datos monetarios inválidos.");
  return crearGenerador();
 }
 protected abstract Generador crearGenerador();
}
