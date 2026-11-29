package ejercicio_2;

public class Main {
    public static void main(String[] args) {
        CreadorConexion creador = new CreadorSQLite();
        creador.probarConexion();

        creador = new CreadorPostgreSQL();
        creador.probarConexion();
    }
}
