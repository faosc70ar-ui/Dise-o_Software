package ejercicio_5;
public class Main {
 public static void main(String[] args){
  mostrar(new CreadorSoldado()); System.out.println(); mostrar(new CreadorDron());
 }
 private static void mostrar(CreadorEnemigo c){
  Enemigo e=c.preparar(); System.out.println("Salud: "+e.salud()+" | Daño: "+e.danio()
   +" | Velocidad: "+e.velocidad()); e.atacar();
 }
}
