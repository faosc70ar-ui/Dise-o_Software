package ejercicio_2;
public class Local implements Almacenamiento {
 public void guardar(String a){System.out.println("Guardando "+a+" en ./archivos");}
 public void recuperar(String a){System.out.println("Recuperando "+a+" desde ./archivos");}
}
