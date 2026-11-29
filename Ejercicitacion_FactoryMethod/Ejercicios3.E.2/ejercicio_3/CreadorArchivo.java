package ejercicio_3;
public class CreadorArchivo extends CreadorAlerta {
 public CanalAlerta crear(){return new AlertaArchivo();}
}
