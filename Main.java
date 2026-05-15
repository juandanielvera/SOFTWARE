import java.util.Scanner;

public class Main {

    static Scanner sc = new Scanner(System.in);

    static SistemaMatricula sistema = new SistemaMatricula();

    public static void main(String[] args) {

        // =========================
        // DATOS DE PRUEBA
        // =========================

        sistema.agregarEstudiante(
                new Estudiante("EST001", "Juan Perez", "1001", "Sexto")
        );

        sistema.agregarEstudiante(
                new Estudiante("EST002", "Laura Gomez", "1002", "Sexto")
        );

        sistema.agregarGrupo(
                new Grupo("6A", "Sexto", "Mañana", 38)
        );

        sistema.agregarGrupo(
                new Grupo("6B", "Sexto", "Tarde", 40)
        );

        int opcion;

        do {

            System.out.println("\n=================================");
            System.out.println("   SISTEMA DE MATRICULA COLEGIO LA INMACULADA");
            System.out.println("=================================");
            System.out.println("1. Registrar estudiante");
            System.out.println("2. Mostrar estudiantes");
            System.out.println("3. Registrar grupo");
            System.out.println("4. Mostrar grupos");
            System.out.println("5. Realizar matricula");
            System.out.println("6. Mostrar matriculas");
            System.out.println("0. Salir");

            System.out.print("Digite una opcion: ");
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {

                case 1:
                    registrarEstudiante();
                    break;

                case 2:
                    sistema.mostrarEstudiantes();
                    break;

                case 3:
                    registrarGrupo();
                    break;

                case 4:
                    sistema.mostrarGrupos();
                    break;

                case 5:
                    realizarMatricula();
                    break;

                case 6:
                    sistema.mostrarMatriculas();
                    break;

                case 0:
                    System.out.println("Programa finalizado");
                    break;

                default:
                    System.out.println("Opcion no valida");
            }

        } while (opcion != 0);
    }

    // =========================
    // REGISTRAR ESTUDIANTE
    // =========================

    public static void registrarEstudiante() {

        System.out.println("\n--- REGISTRAR ESTUDIANTE ---");

        System.out.print("ID estudiante: ");
        String id = sc.nextLine();

        System.out.print("Nombre estudiante: ");
        String nombre = sc.nextLine();

        System.out.print("Documento estudiante: ");
        String documento = sc.nextLine();

        System.out.print("Grado solicitado: ");
        String grado = sc.nextLine();

        Estudiante e = new Estudiante(id, nombre, documento, grado);

        sistema.agregarEstudiante(e);
    }

    // =========================
    // REGISTRAR GRUPO
    // =========================

    public static void registrarGrupo() {

        System.out.println("\n--- REGISTRAR GRUPO ---");

        System.out.print("Codigo grupo: ");
        String codigo = sc.nextLine();

        System.out.print("Grado: ");
        String grado = sc.nextLine();

        System.out.print("Jornada: ");
        String jornada = sc.nextLine();

        System.out.print("Cantidad estudiantes: ");
        int cantidad = sc.nextInt();
        sc.nextLine();

        Grupo g = new Grupo(codigo, grado, jornada, cantidad);

        sistema.agregarGrupo(g);
    }

    // =========================
    // REALIZAR MATRICULA
    // =========================

    public static void realizarMatricula() {

        System.out.println("\n--- REALIZAR MATRICULA ---");

        System.out.print("ID matricula: ");
        String idMatricula = sc.nextLine();

        System.out.print("ID estudiante: ");
        String idEstudiante = sc.nextLine();

        // =========================
        // DATOS ACUDIENTE
        // =========================

        System.out.println("\n--- DATOS ACUDIENTE ---");

        System.out.print("Nombre acudiente: ");
        String nombreAcudiente = sc.nextLine();

        System.out.print("Documento acudiente: ");
        String documentoAcudienteTexto = sc.nextLine();

        System.out.print("Telefono acudiente: ");
        String telefonoAcudiente = sc.nextLine();

        System.out.print("Correo acudiente: ");
        String correoAcudiente = sc.nextLine();

        Acudiente acudiente = new Acudiente(
                nombreAcudiente,
                documentoAcudienteTexto,
                telefonoAcudiente,
                correoAcudiente
        );

        // =========================
        // GRUPO
        // =========================

        System.out.print("Codigo grupo: ");
        String codigoGrupo = sc.nextLine();

        // =========================
        // DOCUMENTOS
        // =========================

        System.out.println("\n--- VALIDACION DOCUMENTOS ---");

        boolean documentoIdentidad = leerSiNo(
                "¿Entrego documento identidad? (s/n): "
        );

        boolean historialAcademico = leerSiNo(
                "¿Entrego historial academico? (s/n): "
        );

        boolean certificadoSalud = leerSiNo(
                "¿Entrego certificado salud? (s/n): "
        );

        boolean fotoEstudiante = leerSiNo(
                "¿Entrego foto estudiante? (s/n): "
        );

        boolean documentoAcudienteCheck = leerSiNo(
                "¿Entrego documento acudiente? (s/n): "
        );

        boolean manualConvivencia = leerSiNo(
                "¿Acepto manual convivencia? (s/n): "
        );

        DocumentoMatricula documentos = new DocumentoMatricula(
                documentoIdentidad,
                historialAcademico,
                certificadoSalud,
                fotoEstudiante,
                documentoAcudienteCheck,
                manualConvivencia
        );

        // =========================
        // HACER MATRICULA
        // =========================

        sistema.hacerMatricula(
                idMatricula,
                idEstudiante,
                acudiente,
                codigoGrupo,
                documentos
        );
    }

    // =========================
    // LEER SI O NO
    // =========================

    public static boolean leerSiNo(String mensaje) {

        while (true) {

            System.out.print(mensaje);

            String respuesta = sc.nextLine();

            if (respuesta.equalsIgnoreCase("s")) {
                return true;
            }

            if (respuesta.equalsIgnoreCase("n")) {
                return false;
            }

            System.out.println("Digite solo s o n");
        }
    }
}