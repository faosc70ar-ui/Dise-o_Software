package ejercicio_9;
public class SensorI2C extends SensorBase {
 public SensorI2C(ConfiguracionSensor c){super(c);}
 public String protocolo(){return "I2C";} public double leer(){verificar();return 48.2;}
}
