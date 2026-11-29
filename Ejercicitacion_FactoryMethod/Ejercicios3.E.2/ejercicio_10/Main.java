package ejercicio_10;
public class Main {
 public static void main(String[] args){
  RegistroFactorias r=new RegistroFactorias();
  r.registrar("ARGENTINA",new CreadorArgentina());r.registrar("CHILE",new CreadorChile());
  SolicitudTitulo s=new SolicitudTitulo("Alex Ejemplo","MZA-12345","Argentina","DNI-DEMO-123");
  try{r.emitir(s).mostrar();}catch(IllegalArgumentException e){System.out.println("No se pudo emitir: "+e.getMessage());}
 }
}
