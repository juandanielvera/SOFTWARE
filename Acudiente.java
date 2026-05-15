public class Acudiente {

    private String nombre;
    private String documento;
    private String telefono;
    private String correo;

    public Acudiente(String nombre, String documento, String telefono, String correo) {
        this.nombre = nombre;
        this.documento = documento;
        this.telefono = telefono;
        this.correo = correo;
    }

    public String getNombre() {
        return nombre;
    }

    public String getDocumento() {
        return documento;
    }

    public String getTelefono() {
        return telefono;
    }

    public String getCorreo() {
        return correo;
    }

    @Override
    public String toString() {
        return "Acudiente: " + nombre +
                " | Documento: " + documento +
                " | Teléfono: " + telefono +
                " | Correo: " + correo;
    }
}