package ejercicio_10;
public final class TituloPropiedad {
 private final String titular, propiedad, jurisdiccion, codigo, firmaDemo;
 public TituloPropiedad(String t,String p,String j,String c,String f){titular=t;propiedad=p;jurisdiccion=j;codigo=c;firmaDemo=f;}
 public void mostrar(){
  System.out.println("=== TÍTULO DE PROPIEDAD (DEMO) ===");
  System.out.println("Titular: "+titular+" | Propiedad: "+propiedad);
  System.out.println("Jurisdicción: "+jurisdiccion+" | Código: "+codigo);
  System.out.println("Hash de demostración: "+firmaDemo);
  System.out.println("Sin validez legal ni firma digital oficial.");
 }
}
