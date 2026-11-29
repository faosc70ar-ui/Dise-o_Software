package ejercicio_10;

public class Turno {
    private String paciente;
    private String profesional;
    private String fecha;
    private String horario;

    public Turno(String paciente, String profesional, String fecha, String horario) {
        this.paciente = paciente;
        this.profesional = profesional;
        this.fecha = fecha;
        this.horario = horario;
    }

    public String getPaciente() { return paciente; }
    public String getProfesional() { return profesional; }
    public String getFecha() { return fecha; }
    public String getHorario() { return horario; }

    public void mostrarDatos() {
        System.out.println("Paciente: " + paciente + " | Profesional: " + profesional
                + " | Fecha: " + fecha + " | Horario: " + horario);
    }
}
