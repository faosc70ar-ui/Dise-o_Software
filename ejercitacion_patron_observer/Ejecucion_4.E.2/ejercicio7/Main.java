package ejercicios.ejercicio7;

public class Main {
    public static void main(String[] args) {
        Canal canalA = new Canal("Canal de Java");
        Canal canalB = new Canal("Canal de Juegos");
        Usuario ana = new Usuario("Ana");
        Usuario juan = new Usuario("Juan");
        canalA.suscribir(ana);
        canalA.suscribir(juan);
        canalB.suscribir(juan);
        canalA.publicarVideo("Observer explicado");
        canalA.cancelarSuscripcion(ana);
        canalB.publicarVideo("Novedades gamer");
    }
}
