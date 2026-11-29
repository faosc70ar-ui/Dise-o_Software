package ejercicio_5;
public abstract class CreadorEnemigo {
 public abstract Enemigo crear();
 public Enemigo preparar(){
  Enemigo e=crear(); System.out.println("Preparado: "+e.nombre());
  System.out.println("Táctica: "+e.tactica()); return e;
 }
}
