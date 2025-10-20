package VIEW;
import javax.swing.JOptionPane;
import model.University;
import model.ErroresUniversidad;

/**
 * Clase principal ejecutable
 * @autor Juan Jose Arguello
 * @version 1.1
 */
public class App {

    /** Instancia de la universidad */
    private static University u = new University();

    /**
     * Metodo principal que inicia la aplicacion
     * @param args Argumentos de linea de comandos
     */
    public static void main(String[] args) {
        try {
            menu();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null,
                "Ocurrio un error inesperado: " + e.getMessage(),
                "Error fatal",
                JOptionPane.ERROR_MESSAGE);
        }
    }

    /**
     * Muestra el menu principal y maneja la interaccion del usuario
     */
    public static void menu() {
        String op = "";
        do {
            try {
                String options = """
                        Elija como desea ingresar:
                        1. Como estudiante.
                        2. Como profesor.
                        3. Salir.
                        """;
                op = JOptionPane.showInputDialog(options);
                if (op == null) break;

                switch (op) {
                    case "1":
                        loginEstudiante();
                        break;
                    case "2":
                        loginProfesor();
                        break;
                    case "3":
                        JOptionPane.showMessageDialog(null, "Cerrando el programa...");
                        break;
                    default:
                        JOptionPane.showMessageDialog(null, "Opcion invalida");
                        break;
                }
            } catch (Exception e) {
                JOptionPane.showMessageDialog(null,
                    "Error general en el menu: " + e.getMessage(),
                    "Error",
                    JOptionPane.WARNING_MESSAGE);
            }
        } while (!"3".equals(op));
    }

    /**
     * Maneja el ingreso y menu de estudiantes
     */
    private static void loginEstudiante() {
        try {
            String email = JOptionPane.showInputDialog("Ingrese el email");
            if (email == null || email.isEmpty()) return;

            String password = JOptionPane.showInputDialog("Ingrese la contrasena");
            if (password == null || password.isEmpty()) return;

            if (!u.searchEmailAndPassword(email, password)) {
                JOptionPane.showMessageDialog(null, "Contrasena o usuario incorrectos");
                return;
            }

            JOptionPane.showMessageDialog(null, "Ingreso completado");
            menuEstudiante(email);

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null,
                "Error en el ingreso de estudiante: " + e.getMessage(),
                "Error",
                JOptionPane.WARNING_MESSAGE);
        }
    }

    /**
     * Menu de opciones del estudiante
     */
    private static void menuEstudiante(String email) {
        String op1 = "";
        do {
            try {
                String options1 = """
                        Seleccione una accion:
                        1. Inscribir materia
                        2. Cancelar materia
                        3. Ver cursos inscritos
                        4. Volver
                        """;
                op1 = JOptionPane.showInputDialog(options1);
                if (op1 == null) break;

                switch (op1) {
                    case "1":
                        inscribirMateria(email);
                        break;
                    case "2":
                        cancelarMateria(email);
                        break;
                    case "3":
                        JOptionPane.showMessageDialog(null, u.showRegisterSubjects(email));
                        break;
                    case "4":
                        JOptionPane.showMessageDialog(null, "Regresando...");
                        break;
                    default:
                        JOptionPane.showMessageDialog(null, "Opcion invalida");
                        break;
                }
            } catch (Exception e) {
                JOptionPane.showMessageDialog(null,
                    "Error en el menu de estudiante: " + e.getMessage(),
                    "Error",
                    JOptionPane.WARNING_MESSAGE);
            }
        } while (!"4".equals(op1));
    }

    /**
     * Permite inscribir una materia con manejo de excepciones personalizadas
     */
    private static void inscribirMateria(String email) {
        try {
            String idSubject = JOptionPane.showInputDialog(
                    "Ingrese el codigo de la materia:\n" + u.showSubjects());
            if (idSubject == null || idSubject.isEmpty()) return;

            String idCourse = JOptionPane.showInputDialog(
                    "Ingrese el grupo de la materia:\n" + u.showCoursesOfSubject(idSubject));
            if (idCourse == null || idCourse.isEmpty()) return;

            JOptionPane.showMessageDialog(null, u.registerSubject(idSubject, idCourse, email));

        } catch (ErroresUniversidad.MateriaNoExisteException e) {
            JOptionPane.showMessageDialog(null,
                "Error: " + e.getMessage(),
                "Materia no encontrada",
                JOptionPane.ERROR_MESSAGE);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null,
                "Error al inscribir materia: " + e.getMessage(),
                "Error",
                JOptionPane.WARNING_MESSAGE);
        }
    }

    /**
     * Permite cancelar una materia con manejo de excepciones personalizadas
     */
    private static void cancelarMateria(String email) {
        try {
            String idSubject1 = JOptionPane.showInputDialog(
                    "Ingrese el codigo de la materia:\n" + u.showSubjects());
            if (idSubject1 == null || idSubject1.isEmpty()) return;

            JOptionPane.showMessageDialog(null, u.cancelSubject(email, idSubject1));

        } catch (ErroresUniversidad.SinMateriasInscritasException e) {
            JOptionPane.showMessageDialog(null,
                "Error: " + e.getMessage(),
                "Sin materias inscritas",
                JOptionPane.WARNING_MESSAGE);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null,
                "Error al cancelar materia: " + e.getMessage(),
                "Error",
                JOptionPane.WARNING_MESSAGE);
        }
    }

    /**
     * Maneja el ingreso de profesores
     */
    private static void loginProfesor() {
        try {
            String emailTeacher = JOptionPane.showInputDialog("Ingrese el email");
            if (emailTeacher == null || emailTeacher.isEmpty()) return;

            String passwordTeacher = JOptionPane.showInputDialog("Ingrese la contrasena");
            if (passwordTeacher == null || passwordTeacher.isEmpty()) return;

            u.searchEmailAndPasswordTeacher(emailTeacher, passwordTeacher);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null,
                "Error en el ingreso del profesor: " + e.getMessage(),
                "Error",
                JOptionPane.WARNING_MESSAGE);
        }
    }
}

