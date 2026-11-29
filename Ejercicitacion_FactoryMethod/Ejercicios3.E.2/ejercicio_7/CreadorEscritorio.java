package ejercicio_7;
public class CreadorEscritorio extends CreadorInterfaz {
 public Boton crearBoton(){return new BotonEscritorio();}
 public Etiqueta crearEtiqueta(){return new EtiquetaEscritorio();}
}
