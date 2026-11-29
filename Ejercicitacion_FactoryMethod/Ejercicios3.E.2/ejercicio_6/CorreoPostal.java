package ejercicio_6;
public class CorreoPostal implements ServicioEnvio {
 public double costo(DatosEnvio d){return 1200+d.peso()*350+d.distancia()*8;}
 public int dias(DatosEnvio d){return 5+(int)(d.distancia()/500);}
 public String nombre(){return "Correo postal tradicional";}
}
