package ejercicio_9;
public class CreadorI2C implements CreadorSensor {
 public Sensor crear(ConfiguracionSensor c){Sensor s=new SensorI2C(c);s.conectar();return s;}
}
