package ejercicio_5;

public class Main {
    public static void main(String[] args){
        var control1 = ControlComponente.getInstancia();
        var control2 = ControlComponente.getInstancia();

        control1.enviarComando("AVANZAR");
        control1.enviarComando("GIRAR_IZQUIERDA");
        control1.enviarComando("DETENER");
        control1.enviarComando("RETROCEDER");

        control1.verificarDisponibilidad();

        control2.apagar();
        control1.verificarDisponibilidad();
        System.out.println("Estado: " + control1.leerEstado());
        control1.enviarComando("DETENER");
        control2.enviarComando("AVANZAR");
    }
}
