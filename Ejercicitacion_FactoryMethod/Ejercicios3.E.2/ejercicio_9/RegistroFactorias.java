package ejercicio_9;
import java.util.concurrent.ConcurrentHashMap;
public class RegistroFactorias {
 private final ConcurrentHashMap<String,CreadorSensor> registro=new ConcurrentHashMap<>();
 public void registrar(String p,CreadorSensor c){
  if(p==null||p.isBlank()||c==null)throw new IllegalArgumentException("Registro inválido.");
  registro.put(p.toUpperCase(),c);
 }
 public Sensor crear(String p,ConfiguracionSensor c){
  CreadorSensor creador=registro.get(p.toUpperCase());
  if(creador==null)throw new IllegalArgumentException("Protocolo no registrado.");
  return creador.crear(c);
 }
}
