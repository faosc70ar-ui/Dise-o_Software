package ejercicio_7;
public abstract class CreadorInterfaz {
 public abstract Boton crearBoton(); public abstract Etiqueta crearEtiqueta();
 public final void mostrar(){
  Etiqueta e=crearEtiqueta(); Boton b=crearBoton(); e.renderizar(); b.renderizar(); b.interactuar();
 }
}
