package ejercicio_9;
public class Main {
 public static void main(String[] args){
  RegistroFactorias r=new RegistroFactorias();
  r.registrar("MODBUS",new CreadorModBus());r.registrar("I2C",new CreadorI2C());r.registrar("SPI",new CreadorSPI());
  Metricas m=new Metricas();
  try(Sensor s=r.crear("MODBUS",new ConfiguracionSensor("sensor-temperatura-01",10,9600))){
   System.out.println("Lectura: "+s.leer());m.sumar(s.protocolo());
   System.out.println("Lecturas registradas: "+m.total(s.protocolo()));
  }catch(RuntimeException e){System.out.println("Error de inicialización: "+e.getMessage());}
 }
}
