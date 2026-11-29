package ejercicio_3;

public class Main {
    public static void main(String[] args) {
        var login1 =  Login.getInstancia();
        var login2 = Login.getInstancia();

        login1.registrarAdvertencia("Memoria baja");
        login1.registrarError("Contrasenia incorrecta");
        login1.registrarInfo("Iniciaste sesion correctamente");
        System.out.println("_________________________________________");
        login2.registrarAdvertencia("Memoria baja");
        login2.registrarError("Error de conexion");
        login2.registrarInfo("Aplicacion iniciada");
    }
}
