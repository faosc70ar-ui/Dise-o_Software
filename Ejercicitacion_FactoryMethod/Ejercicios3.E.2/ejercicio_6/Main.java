package ejercicio_6;
public class Main {
 public static void main(String[] args){
  DatosEnvio d=new DatosEnvio(2.5,350,"Mendoza",true);
  mostrar(new CreadorCorreo(),d); mostrar(new CreadorExpreso(),d); mostrar(new CreadorRetiro(),d);
 }
 private static void mostrar(CreadorEnvio c,DatosEnvio d){
  ServicioEnvio s=c.crear(d); System.out.println(s.nombre());
  System.out.printf("Costo: $%.2f | Entrega: %d días%n",s.costo(d),s.dias(d));
 }
}
