package ejercicio_6;
public class Expreso implements ServicioEnvio {
 public double costo(DatosEnvio d){return 2500+d.peso()*600+d.distancia()*15;}
 public int dias(DatosEnvio d){return 1+(int)(d.distancia()/1000);}
 public String nombre(){return "Envío expreso privado";}
}
