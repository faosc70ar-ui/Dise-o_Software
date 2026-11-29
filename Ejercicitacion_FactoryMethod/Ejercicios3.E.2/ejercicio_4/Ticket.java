package ejercicio_4;
public class Ticket implements Generador {
 public void emitir(DatosFactura d){
  System.out.println("===== TICKET DE CAJA =====");
  System.out.println("Cliente: "+d.getCliente());
  System.out.printf("Subtotal $%.2f%nTOTAL $%.2f%n",d.getSubtotal(),d.total());
 }
}
