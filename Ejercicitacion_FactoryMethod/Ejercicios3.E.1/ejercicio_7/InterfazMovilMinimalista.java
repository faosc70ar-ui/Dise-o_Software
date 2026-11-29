package ejercicio_7;

public class InterfazMovilMinimalista implements InterfazGrafica {
    @Override
    public void mostrarBoton() {
        System.out.println("Botón móvil con estilo minimalista.");
    }

    @Override
    public void mostrarCampoTexto() {
        System.out.println("Campo de texto móvil con estilo minimalista.");
    }

    @Override
    public void ejecutarInteraccion() {
        System.out.println("Móvil: toque detectado y texto ingresado.");
    }
}
