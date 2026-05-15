import java.time.LocalDate;

public class Matricula {

    private String id;
    private Estudiante estudiante;
    private Acudiente acudiente;
    private Grupo grupo;
    private DocumentoMatricula documentos;
    private LocalDate fecha;
    private String estado;

    public Matricula(
            String id,
            Estudiante estudiante,
            Acudiente acudiente,
            Grupo grupo,
            DocumentoMatricula documentos
    ) {
        this.id = id;
        this.estudiante = estudiante;
        this.acudiente = acudiente;
        this.grupo = grupo;
        this.documentos = documentos;
        this.fecha = LocalDate.now();
        this.estado = "Activa";
    }

    public String getId() {
        return id;
    }

    public Estudiante getEstudiante() {
        return estudiante;
    }

    public Grupo getGrupo() {
        return grupo;
    }

    public String getEstado() {
        return estado;
    }

    public void cancelar() {
        this.estado = "Cancelada";
    }

    @Override
    public String toString() {
        return "Matrícula: " + id +
                " | Fecha: " + fecha +
                " | Estado: " + estado +
                "\n  Estudiante: " + estudiante.getNombre() +
                " | Documento: " + estudiante.getDocumento() +
                "\n  " + acudiente +
                "\n  Grupo: " + grupo.getCodigo() + " - " + grupo.getGrado() +
                "\n  Documentos: " + documentos;
    }
}