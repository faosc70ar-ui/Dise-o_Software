package ejercicio_6;
public class DatosEnvio {
 private final double peso, distancia; private final String destino; private final boolean admiteExpreso;
 public DatosEnvio(double p,double d,String destino,boolean a){peso=p;distancia=d;this.destino=destino;admiteExpreso=a;}
 public double peso(){return peso;} public double distancia(){return distancia;}
 public String destino(){return destino;} public boolean admiteExpreso(){return admiteExpreso;}
}
