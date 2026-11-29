package ejercicio_9;
public class CreadorModBus implements CreadorSensor {
 public Sensor crear(ConfiguracionSensor c){Sensor s=new SensorModBus(c);s.conectar();return s;}
}
