public class DocumentoMatricula {

    private boolean documentoIdentidad;
    private boolean historialAcademico;
    private boolean certificadoSalud;
    private boolean fotoEstudiante;
    private boolean documentoAcudiente;
    private boolean manualConvivenciaAceptado;

    public DocumentoMatricula(
            boolean documentoIdentidad,
            boolean historialAcademico,
            boolean certificadoSalud,
            boolean fotoEstudiante,
            boolean documentoAcudiente,
            boolean manualConvivenciaAceptado
    ) {
        this.documentoIdentidad = documentoIdentidad;
        this.historialAcademico = historialAcademico;
        this.certificadoSalud = certificadoSalud;
        this.fotoEstudiante = fotoEstudiante;
        this.documentoAcudiente = documentoAcudiente;
        this.manualConvivenciaAceptado = manualConvivenciaAceptado;
    }

    public boolean estanCompletos() {
        return documentoIdentidad &&
                historialAcademico &&
                certificadoSalud &&
                fotoEstudiante &&
                documentoAcudiente &&
                manualConvivenciaAceptado;
    }

    private String estado(boolean valor) {
        return valor ? "OK" : "FALTA";
    }

    @Override
    public String toString() {
        return "Documento identidad: " + estado(documentoIdentidad) +
                " | Historial académico: " + estado(historialAcademico) +
                " | Certificado salud: " + estado(certificadoSalud) +
                " | Foto: " + estado(fotoEstudiante) +
                " | Documento acudiente: " + estado(documentoAcudiente) +
                " | Manual convivencia: " + estado(manualConvivenciaAceptado);
    }
}