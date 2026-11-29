package ejercicio_9;
public class ConfiguracionSensor {
 private final String id; private final int direccion, velocidad;
 public ConfiguracionSensor(String id,int direccion,int velocidad){this.id=id;this.direccion=direccion;this.velocidad=velocidad;}
 public String id(){return id;} public int direccion(){return direccion;} public int velocidad(){return velocidad;}
}
