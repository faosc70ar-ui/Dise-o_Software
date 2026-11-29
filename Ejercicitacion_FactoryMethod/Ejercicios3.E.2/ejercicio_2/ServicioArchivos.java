package ejercicio_2;
public class ServicioArchivos {
 private final Almacenamiento almacenamiento;
 public ServicioArchivos(CreadorAlmacenamiento c){almacenamiento=c.crear();}
 public void procesar(String a){almacenamiento.guardar(a); almacenamiento.recuperar(a);}
}
