package ejercicio_8;

public class CreadorGZ extends CreadorCompresor {
    @Override
    public Compresor crearCompresor() {
        return new CompresorGZ();
    }
}
