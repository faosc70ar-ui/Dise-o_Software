package ejercicio_9;
public class SensorSPI extends SensorBase {
 public SensorSPI(ConfiguracionSensor c){super(c);}
 public String protocolo(){return "SPI";} public double leer(){verificar();return 19.8;}
}
