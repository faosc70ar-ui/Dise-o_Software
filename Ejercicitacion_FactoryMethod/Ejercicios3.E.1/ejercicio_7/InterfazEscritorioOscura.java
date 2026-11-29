package ejercicio_7;

public class InterfazEscritorioOscura implements InterfazGrafica {
    @Override
    public void mostrarBoton() {
        System.out.println("Botón de escritorio con tema oscuro.");
    }

    @Override
    public void mostrarCampoTexto() {
        System.out.println("Campo de texto de escritorio con tema oscuro.");
    }

    @Override
    public void ejecutarInteraccion() {
        System.out.println("Escritorio: botón pulsado y texto ingresado.");
    }
}
