package ejercicio_10;
public class CreadorArgentina extends CreadorTitulo {
 protected void validarJurisdiccion(SolicitudTitulo s){
  if(!"Argentina".equalsIgnoreCase(s.jurisdiccion()))throw new IllegalArgumentException("Factoría exclusiva para Argentina.");
 }
}
