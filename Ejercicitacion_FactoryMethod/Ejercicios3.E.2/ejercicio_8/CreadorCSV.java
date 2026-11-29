package ejercicio_8;
public class CreadorCSV extends CreadorImportador {
 public Importador crear(){return new ImportadorCSV();}
}
