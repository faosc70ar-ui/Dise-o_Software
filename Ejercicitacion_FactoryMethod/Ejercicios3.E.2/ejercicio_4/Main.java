package ejercicio_4;
public class Main {
 public static void main(String[] args){
  DatosFactura d=new DatosFactura("Axel",25000,21);
  new CreadorPDF().crear(d).emitir(d);
  System.out.println();
  new CreadorTicket().crear(d).emitir(d);
 }
}
