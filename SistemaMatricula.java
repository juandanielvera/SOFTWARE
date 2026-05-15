import java.util.ArrayList;

public class SistemaMatricula {

    ArrayList<Estudiante> estudiantes = new ArrayList<>();
    ArrayList<Grupo> grupos = new ArrayList<>();
    ArrayList<Matricula> matriculas = new ArrayList<>();

    public void agregarEstudiante(Estudiante e) {
        estudiantes.add(e);
        System.out.println("Estudiante agregado");
    }

    public void mostrarEstudiantes() {
        if (estudiantes.size() == 0) {
            System.out.println("No hay estudiantes");
        } else {
            for (int i = 0; i < estudiantes.size(); i++) {
                System.out.println(estudiantes.get(i));
            }
        }
    }

    public Estudiante buscarEstudiante(String id) {
        for (int i = 0; i < estudiantes.size(); i++) {
            if (estudiantes.get(i).getId().equals(id)) {
                return estudiantes.get(i);
            }
        }
        return null;
    }

    public void agregarGrupo(Grupo g) {
        grupos.add(g);
        System.out.println("Grupo agregado");
    }

    public void mostrarGrupos() {
        if (grupos.size() == 0) {
            System.out.println("No hay grupos");
        } else {
            for (int i = 0; i < grupos.size(); i++) {
                System.out.println(grupos.get(i));
            }
        }
    }

    public Grupo buscarGrupo(String codigo) {
        for (int i = 0; i < grupos.size(); i++) {
            if (grupos.get(i).getCodigo().equals(codigo)) {
                return grupos.get(i);
            }
        }
        return null;
    }

    public boolean estudianteYaMatriculado(Estudiante e) {
        for (int i = 0; i < matriculas.size(); i++) {
            if (matriculas.get(i).getEstudiante().getId().equals(e.getId())) {
                return true;
            }
        }
        return false;
    }

    public void hacerMatricula(String idMatricula, String idEstudiante, Acudiente acudiente,
                               String codigoGrupo, DocumentoMatricula documentos) {

        Estudiante estudiante = buscarEstudiante(idEstudiante);
        Grupo grupo = buscarGrupo(codigoGrupo);

        if (estudiante == null) {
            System.out.println("El estudiante no existe");
            return;
        }

        if (grupo == null) {
            System.out.println("El grupo no existe");
            return;
        }

        if (estudianteYaMatriculado(estudiante)) {
            System.out.println("El estudiante ya esta matriculado");
            return;
        }

        if (!documentos.estanCompletos()) {
            System.out.println("Faltan documentos");
            return;
        }

        if (!grupo.tieneCupoDisponible()) {
            System.out.println("No hay cupos en este grupo");
            return;
        }

        Matricula m = new Matricula(idMatricula, estudiante, acudiente, grupo, documentos);

        matriculas.add(m);
        grupo.agregarEstudiante();
        estudiante.setEstado("Matriculado");

        System.out.println("Matricula realizada");
    }

    public void mostrarMatriculas() {
        if (matriculas.size() == 0) {
            System.out.println("No hay matriculas");
        } else {
            for (int i = 0; i < matriculas.size(); i++) {
                System.out.println(matriculas.get(i));
            }
        }
    }
}