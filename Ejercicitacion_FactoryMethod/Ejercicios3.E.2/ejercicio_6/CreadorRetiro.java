package ejercicio_6;
public class CreadorRetiro extends CreadorEnvio {
 protected ServicioEnvio crearServicio(){return new RetiroSucursal();}
}
