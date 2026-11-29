package ejercicio_10;
import java.util.concurrent.ConcurrentHashMap;
public class RegistroFactorias {
 private final ConcurrentHashMap<String,CreadorTitulo> creadores=new ConcurrentHashMap<>();
 public void registrar(String j,CreadorTitulo c){
  if(j==null||j.isBlank()||c==null)throw new IllegalArgumentException("Registro inválido.");
  creadores.put(j.toUpperCase(),c);
 }
 public TituloPropiedad emitir(SolicitudTitulo s){
  if(s==null||s.jurisdiccion()==null)throw new IllegalArgumentException("Solicitud sin jurisdicción.");
  CreadorTitulo c=creadores.get(s.jurisdiccion().toUpperCase());
  if(c==null)throw new IllegalArgumentException("No existe factoría para esa jurisdicción.");
  return c.emitir(s);
 }
}
