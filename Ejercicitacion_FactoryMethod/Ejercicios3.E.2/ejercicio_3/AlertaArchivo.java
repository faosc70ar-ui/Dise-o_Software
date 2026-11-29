package ejercicio_3;
import java.nio.file.*;
import java.io.IOException;
public class AlertaArchivo implements CanalAlerta {
 public void enviar(String m){
  try {Files.writeString(Path.of("alertas.log"),m+System.lineSeparator(),
    StandardOpenOption.CREATE,StandardOpenOption.APPEND);
   System.out.println("Alerta guardada en alertas.log");
  } catch(IOException e){System.out.println("Error al guardar: "+e.getMessage());}
 }
}
