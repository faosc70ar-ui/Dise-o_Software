package ejercicio_9;
import java.util.concurrent.atomic.AtomicBoolean;
public abstract class SensorBase implements Sensor {
 protected final ConfiguracionSensor c; private final AtomicBoolean conectado=new AtomicBoolean(false);
 protected SensorBase(ConfiguracionSensor c){this.c=c;}
 public void conectar(){
  if(c==null || c.id()==null || c.id().isBlank() || c.direccion()<0 || c.direccion()>65535 || c.velocidad()<=0)
   throw new IllegalArgumentException("Configuración de hardware inválida.");
  conectado.set(true); System.out.println(protocolo()+" conectado: "+c.id());
 }
 protected void verificar(){if(!conectado.get())throw new IllegalStateException("Sensor desconectado.");}
 public void close(){if(conectado.compareAndSet(true,false))System.out.println(protocolo()+" desconectado.");}
}
