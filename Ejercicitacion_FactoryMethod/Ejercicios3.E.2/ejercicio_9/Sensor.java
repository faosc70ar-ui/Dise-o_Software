package ejercicio_9;
public interface Sensor extends AutoCloseable {
 void conectar(); double leer(); String protocolo(); void close();
}
