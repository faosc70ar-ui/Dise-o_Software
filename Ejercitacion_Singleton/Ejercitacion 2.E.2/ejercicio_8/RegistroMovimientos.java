package ejercicio_8;

import java.util.HashMap;
import java.util.LinkedList;

public class RegistroMovimientos {
    private static RegistroMovimientos instancia;
    private LinkedList<Movimiento> movimientos;

    private RegistroMovimientos() {
        movimientos = new LinkedList<>();
    }

    public static RegistroMovimientos getInstancia() {
        if (instancia == null) {
            instancia = new RegistroMovimientos();
        }
        return instancia;
    }

    public void registrarEntrada(String codigo, int cantidad, String sector) {
        registrarMovimiento(codigo, "ENTRADA", cantidad, sector);
    }

    public void registrarSalida(String codigo, int cantidad, String sector) {
        if (cantidad <= 0) {
            System.out.println("La cantidad debe ser positiva");
            return;
        }

        if (calcularSaldo(codigo) < cantidad) {
            System.out.println("No hay saldo suficiente para realizar la salida");
            return;
        }

        registrarMovimiento(codigo, "SALIDA", cantidad, sector);
    }

    private void registrarMovimiento(String codigo, String tipo, int cantidad, String sector) {
        if (codigo == null || codigo.isBlank() || sector == null || sector.isBlank() || cantidad <= 0) {
            System.out.println("Datos del movimiento invalidos");
            return;
        }

        movimientos.add(new Movimiento(codigo, tipo, cantidad, sector));
        System.out.println(tipo + " registrada para " + codigo);
    }

    public int calcularSaldo(String codigo) {
        int saldo = 0;
        for (Movimiento movimiento : movimientos) {
            if (movimiento.getCodigoInsumo().equalsIgnoreCase(codigo)) {
                if (movimiento.getTipo().equals("ENTRADA")) {
                    saldo += movimiento.getCantidad();
                } else {
                    saldo -= movimiento.getCantidad();
                }
            }
        }
        return saldo;
    }

    public void mostrarHistorial() {
        for (Movimiento movimiento : movimientos) {
            movimiento.mostrarDatos();
        }
    }

    public void mostrarPorInsumo(String codigo) {
        for (Movimiento movimiento : movimientos) {
            if (movimiento.getCodigoInsumo().equalsIgnoreCase(codigo)) {
                movimiento.mostrarDatos();
            }
        }
    }

    public void mostrarPorSector(String sector) {
        for (Movimiento movimiento : movimientos) {
            if (movimiento.getSector().equalsIgnoreCase(sector)) {
                movimiento.mostrarDatos();
            }
        }
    }

    public void mostrarSaldos() {
        HashMap<String, Integer> saldos = new HashMap<>();
        for (Movimiento movimiento : movimientos) {
            String codigo = movimiento.getCodigoInsumo();
            int saldo = saldos.getOrDefault(codigo, 0);
            if (movimiento.getTipo().equals("ENTRADA")) {
                saldo += movimiento.getCantidad();
            } else {
                saldo -= movimiento.getCantidad();
            }
            saldos.put(codigo, saldo);
        }

        System.out.println("\nSaldos actuales:");
        for (String codigo : saldos.keySet()) {
            System.out.println(codigo + ": " + saldos.get(codigo));
        }
    }
}
