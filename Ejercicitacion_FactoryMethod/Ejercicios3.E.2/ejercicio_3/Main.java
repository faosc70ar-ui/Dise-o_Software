package ejercicio_3;
public class Main {
 public static void main(String[] args){
  new ServicioMonitoreo(new CreadorConsola()).alertar("Servidor funcionando.");
  new ServicioMonitoreo(new CreadorArchivo()).alertar("Memoria superior al 80%.");
 }
}
