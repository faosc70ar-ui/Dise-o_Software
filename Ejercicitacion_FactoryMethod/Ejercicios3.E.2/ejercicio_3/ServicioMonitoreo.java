package ejercicio_3;
public class ServicioMonitoreo {
 private final CanalAlerta canal;
 public ServicioMonitoreo(CreadorAlerta c){canal=c.crear();}
 public void alertar(String m){canal.enviar(m);}
}
