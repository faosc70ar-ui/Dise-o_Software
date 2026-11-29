package ejercicio_4;
public class FacturaPDF implements Generador {
 public void emitir(DatosFactura d){
  System.out.println("[FACTURA PDF] Cliente: "+d.getCliente());
  System.out.printf("Subtotal: $%.2f | Impuesto: %.1f%% | Total: $%.2f%n",d.getSubtotal(),d.getImpuesto(),d.total());
 }
}
