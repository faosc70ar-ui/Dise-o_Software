package ejercicio_7;

import java.util.LinkedList;

public class GeneradorNumeros {
    private static GeneradorNumeros instancia;
    private int ultimoNumero;
    private LinkedList<NumeroAtencion> historial;

    private GeneradorNumeros() {
        ultimoNumero = 0;
        historial = new LinkedList<>();
    }

    public static GeneradorNumeros getInstancia() {
        if (instancia == null) {
            instancia = new GeneradorNumeros();
        }
        return instancia;
    }

    public int generarNumero(String terminal) {
        if (terminal == null || terminal.isBlank()) {
            System.out.println("Terminal invalida");
            return -1;
        }

        ultimoNumero++;
        historial.add(new NumeroAtencion(ultimoNumero, terminal));
        System.out.println("Terminal " + terminal + " recibe el numero " + ultimoNumero);
        return ultimoNumero;
    }

    public int getUltimoNumero() {
        return ultimoNumero;
    }

    public void mostrarHistorial() {
        for (NumeroAtencion numero : historial) {
            numero.mostrarDatos();
        }
    }
}
