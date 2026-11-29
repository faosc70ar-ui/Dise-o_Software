package ejercicio_4;
public class CreadorTicket extends CreadorComprobante {
 protected Generador crearGenerador(){return new Ticket();}
}
