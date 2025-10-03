import javax.swing.JOptionPane;
import model.University;
import model.ErroresUniversidad; // Importa tus excepciones personalizadas
/**
 * Clase principal ejecutable
 * @autor Juan José Argüello
 * @version 1.0
 */
public class App {
    /** Instancia de la universidad */
    private static University u = new University();

    /**
     * Método principal que inicia la aplicación
     * @param args Argumentos de línea de comandos
     */

    public static void main(String[] args) {
        menu();
    }
    /**
     * Muestra el menú principal y maneja la interacción del usuario
     */

    public static void menu() {
        String op = "";
        do {
            String options = """
                    Eliga como desea ingresar:
                    1. Como estudiante.
                    2. Como profesor.
                    3. Salir.
                    """;
            op = JOptionPane.showInputDialog(options);

            switch (op) {
                case "1": // Ingreso como estudiante
                    String email = JOptionPane.showInputDialog("Ingrese el email");
                    String password = JOptionPane.showInputDialog("Ingrese la contraseña");

                    if (u.searchEmailAndPassword(email, password)) {
                        JOptionPane.showMessageDialog(null, "Ingreso completado");
                    } else {
                        JOptionPane.showMessageDialog(null, "Contraseña o Usuario incorrectos");
                        break;
                    }

                    String op1 = "";
                    do {
                        String options1 = """
                                Seleccione una acción:
                                1. Inscribir materia
                                2. Cancelar materia
                                3. Ver cursos inscritos
                                4. Volver
                                """;
                        op1 = JOptionPane.showInputDialog(options1);

                        switch (op1) {
                            case "1": // Inscribir materia
                                String idSubject = JOptionPane.showInputDialog(
                                        "Ingrese el código de la materia: \n" + u.showSubjects());
                                String idCourse = "";
                                try {
                                    idCourse = JOptionPane.showInputDialog(
                                            "Ingrese el grupo de la materia: \n" + u.showCoursesOfSubject(idSubject));
                                    JOptionPane.showMessageDialog(null,
                                            u.registerSubject(idSubject, idCourse, email));
                                } catch (ErroresUniversidad.MateriaNoExisteException e) {
                                    JOptionPane.showMessageDialog(null, " Error: " + e.getMessage());
                                }
                                break;

                            case "2": // Cancelar materia
                                String idSubject1 = JOptionPane.showInputDialog(
                                        "Ingrese el código de la materia: \n" + u.showSubjects());
                                try {
                                    JOptionPane.showMessageDialog(null,
                                            u.cancelSubject(email, idSubject1));
                                } catch (ErroresUniversidad.SinMateriasInscritasException e) {
                                    JOptionPane.showMessageDialog(null, " Error: " + e.getMessage());
                                }
                                break;

                            case "3": // Ver cursos inscritos
                                JOptionPane.showMessageDialog(null, u.showRegisterSubjects(email));
                                break;

                            case "4":
                                JOptionPane.showMessageDialog(null, "Regresando...");
                                break;

                            default:
                                JOptionPane.showMessageDialog(null, "Opción inválida");
                                break;
                        }
                    } while (!op1.equals("4"));
                    break;

                case "2": // Ingreso como profesor
                    String emailTeacher = JOptionPane.showInputDialog("Ingrese el email");
                    String passwordTeacher = JOptionPane.showInputDialog("Ingrese la contraseña");
                    u.searchEmailAndPasswordTeacher(emailTeacher, passwordTeacher);
                    break;

                case "3":
                    JOptionPane.showMessageDialog(null, "Cerrando el programa...");
                    break;

                default:
                    JOptionPane.showMessageDialog(null, "Opción inválida");
                    break;
            }
        } while (!op.equals("3"));
    }
}
