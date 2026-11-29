package ejercicio_10;
public class CreadorChile extends CreadorTitulo {
 protected void validarJurisdiccion(SolicitudTitulo s){
  if(!"Chile".equalsIgnoreCase(s.jurisdiccion()))throw new IllegalArgumentException("Factoría exclusiva para Chile.");
 }
}
