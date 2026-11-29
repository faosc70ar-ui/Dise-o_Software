package ejercicio_8;
public abstract class CreadorImportador {
 public abstract Importador crear();
 public void procesar(String contenido){crear().importar(contenido);}
}
