package ejercicio_6;
public class CreadorCorreo extends CreadorEnvio {
 protected ServicioEnvio crearServicio(){return new CorreoPostal();}
}
