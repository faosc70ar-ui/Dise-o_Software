package ejercicios.ejercicio3;

public class Main {
    public static void main(String[] args) {
        Juego juego = new Juego();
        PuntuacionObserver pantalla = new PantallaJuego();
        PuntuacionObserver records = new RegistroRecords();
        juego.agregarObservador(pantalla);
        juego.agregarObservador(records);
        juego.sumarPuntos(100);
        juego.sumarPuntos(50);
        juego.quitarObservador(pantalla);
        juego.sumarPuntos(200);
    }
}
