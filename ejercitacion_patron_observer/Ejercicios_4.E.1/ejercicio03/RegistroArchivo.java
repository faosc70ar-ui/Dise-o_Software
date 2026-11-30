package observer.ejercicio03;

import java.io.FileWriter;
import java.io.IOException;

public class RegistroArchivo implements ObservadorAuditoria {
    @Override
    public void registrar(String mensaje) {
        try {
            FileWriter escritor = new FileWriter("auditoria.txt", true);
            escritor.write(mensaje + System.lineSeparator());
            escritor.close();
            System.out.println("[ARCHIVO] Registro guardado.");
        } catch (IOException e) {
            System.out.println("No se pudo escribir el archivo: " + e.getMessage());
        }
    }
}
