public class Estudiante {

    private String id;
    private String nombre;
    private String documento;
    private String gradoSolicitado;
    private String estado;

    public Estudiante(String id, String nombre, String documento, String gradoSolicitado) {
        this.id = id;
        this.nombre = nombre;
        this.documento = documento;
        this.gradoSolicitado = gradoSolicitado;
        this.estado = "Pendiente";
    }

    public String getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getDocumento() {
        return documento;
    }

    public String getGradoSolicitado() {
        return gradoSolicitado;
    }

    public String getEstado() {
        return estado;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setDocumento(String documento) {
        this.documento = documento;
    }

    public void setGradoSolicitado(String gradoSolicitado) {
        this.gradoSolicitado = gradoSolicitado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    @Override
    public String toString() {
        return "ID: " + id +
                " | Nombre: " + nombre +
                " | Documento: " + documento +
                " | Grado: " + gradoSolicitado +
                " | Estado: " + estado;
    }
}