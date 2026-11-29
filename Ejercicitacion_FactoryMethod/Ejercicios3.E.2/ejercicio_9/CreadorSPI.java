package ejercicio_9;
public class CreadorSPI implements CreadorSensor {
 public Sensor crear(ConfiguracionSensor c){Sensor s=new SensorSPI(c);s.conectar();return s;}
}
