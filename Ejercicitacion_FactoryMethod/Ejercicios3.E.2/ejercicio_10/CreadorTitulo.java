package ejercicio_10;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
public abstract class CreadorTitulo {
 public final TituloPropiedad emitir(SolicitudTitulo s){
  if(s==null||vacio(s.titular())||vacio(s.propiedad())||vacio(s.jurisdiccion())||vacio(s.documento()))
   throw new IllegalArgumentException("Faltan datos obligatorios.");
  validarJurisdiccion(s);
  return new TituloPropiedad(s.titular(),s.propiedad(),s.jurisdiccion(),
    "DEMO-"+hash(s.propiedad()),"SHA-256-DEMO-"+hash(s.titular()+s.documento()));
 }
 protected abstract void validarJurisdiccion(SolicitudTitulo s);
 protected String hash(String dato){
  try{
   byte[] bytes=MessageDigest.getInstance("SHA-256").digest(dato.getBytes(StandardCharsets.UTF_8));
   StringBuilder r=new StringBuilder();for(int i=0;i<8;i++)r.append(String.format("%02x",bytes[i]));return r.toString();
  }catch(NoSuchAlgorithmException e){throw new IllegalStateException(e);}
 }
 private boolean vacio(String s){return s==null||s.isBlank();}
}
