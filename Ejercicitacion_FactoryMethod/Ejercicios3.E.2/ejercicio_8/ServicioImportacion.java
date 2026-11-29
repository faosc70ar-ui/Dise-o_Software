package ejercicio_8;
public class ServicioImportacion {
 private final CreadorImportador creador;
 public ServicioImportacion(CreadorImportador c){creador=c;}
 public void ejecutar(String contenido){creador.procesar(contenido);}
}
