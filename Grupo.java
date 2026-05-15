public class Grupo {

    public static final int CUPO_MAXIMO = 40;

    private String codigo;
    private String grado;
    private String jornada;
    private int estudiantesActuales;

    public Grupo(String codigo, String grado, String jornada, int estudiantesActuales) {
        this.codigo = codigo;
        this.grado = grado;
        this.jornada = jornada;
        this.estudiantesActuales = estudiantesActuales;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getGrado() {
        return grado;
    }

    public String getJornada() {
        return jornada;
    }

    public int getEstudiantesActuales() {
        return estudiantesActuales;
    }

    public boolean tieneCupoDisponible() {
        return estudiantesActuales < CUPO_MAXIMO;
    }

    public int cuposDisponibles() {
        return CUPO_MAXIMO - estudiantesActuales;
    }

    public void agregarEstudiante() {
        if (tieneCupoDisponible()) {
            estudiantesActuales++;
        }
    }

    @Override
    public String toString() {
        return "Codigo: " + codigo +
                " | Grado: " + grado +
                " | Jornada: " + jornada +
                " | Estudiantes: " + estudiantesActuales +
                "/" + CUPO_MAXIMO;
    }
}