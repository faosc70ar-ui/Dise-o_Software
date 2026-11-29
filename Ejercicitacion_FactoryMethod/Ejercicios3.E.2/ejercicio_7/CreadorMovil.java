package ejercicio_7;
public class CreadorMovil extends CreadorInterfaz {
 public Boton crearBoton(){return new BotonMovil();}
 public Etiqueta crearEtiqueta(){return new EtiquetaMovil();}
}
