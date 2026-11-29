package ejercicio_5;
public class Soldado implements Enemigo {
 public String nombre(){return "Soldado raso";} public int salud(){return 120;}
 public int danio(){return 18;} public double velocidad(){return 3.5;}
 public String tactica(){return "Avanza usando cobertura";} public void atacar(){System.out.println("Dispara su rifle.");}
}
