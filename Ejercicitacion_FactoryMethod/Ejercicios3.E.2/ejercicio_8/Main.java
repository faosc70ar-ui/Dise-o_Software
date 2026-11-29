package ejercicio_8;
public class Main {
 public static void main(String[] args){
  new ServicioImportacion(new CreadorCSV()).ejecutar("id,nombre | 1,Ana");
  new ServicioImportacion(new CreadorXML()).ejecutar("<usuario>Ana</usuario>");
  new ServicioImportacion(new CreadorJSON()).ejecutar("{id:1,nombre:Ana}");
 }
}
