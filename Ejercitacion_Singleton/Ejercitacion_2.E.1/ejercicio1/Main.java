package Ejercicio1;

import java.util.Scanner;

public class Main {
    static Scanner scanner = new Scanner(System.in);
    public static void main(String[] args) {
        var modulo1 = Confinguracion.getInstacia();
        var modulo2 = Confinguracion.getInstacia();

        System.out.println("claves:");
        Confinguracion.mostrarClaves();
        System.out.println("_____________________________________");
        System.out.println("ingresar configuración a consultar modulo 1: ");
        var clave = scanner.nextLine();
        modulo1.mostrarConfiguracion(clave);


        System.out.println("_____________________________________");
        System.out.println("ingresar configuración a consultar modulo 2: ");
        clave = scanner.nextLine();
        modulo2.mostrarConfiguracion(clave);

        //comprobación de que están usando la misma instancia los dos modulos
        System.out.println("_____________________________________");
        System.out.println("misma instancia: " + (modulo1 == modulo2));
    }

}
