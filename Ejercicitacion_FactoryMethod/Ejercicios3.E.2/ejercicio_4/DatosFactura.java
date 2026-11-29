package ejercicio_4;
public class DatosFactura {
 private final String cliente; private final double subtotal, impuesto;
 public DatosFactura(String c,double s,double i){cliente=c;subtotal=s;impuesto=i;}
 public String getCliente(){return cliente;} public double getSubtotal(){return subtotal;}
 public double getImpuesto(){return impuesto;} public double total(){return subtotal+subtotal*impuesto/100;}
}
