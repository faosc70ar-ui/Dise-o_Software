package ejercicio_2;
public class Main {
 public static void main(String[] args){
  System.out.println("=== Disco local ===");
  new ServicioArchivos(new CreadorLocal()).procesar("video.mp4");
  System.out.println("\n=== Nube ===");
  new ServicioArchivos(new CreadorNube()).procesar("foto.png");
 }
}
