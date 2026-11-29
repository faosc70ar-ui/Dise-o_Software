package ejercicio_1;
public class Main {
 public static void main(String[] args){
  mostrar(new CreadorEstudiante().crear());
  mostrar(new CreadorDocente().crear());
 }
 private static void mostrar(Perfil p){
  System.out.println("Rol: "+p.rol());
  System.out.println("Permisos: "+p.permisos());
  System.out.println("------------------------------");
 }
}
