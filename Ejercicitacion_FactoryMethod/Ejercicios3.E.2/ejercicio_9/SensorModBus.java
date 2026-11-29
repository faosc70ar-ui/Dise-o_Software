package ejercicio_9;
public class SensorModBus extends SensorBase {
 public SensorModBus(ConfiguracionSensor c){super(c);}
 public String protocolo(){return "ModBus";} public double leer(){verificar();return 24.6;}
}
