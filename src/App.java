import java.util.Scanner;

import javax.swing.JOptionPane;

import model.University;

public class App {
    private static University u = new University();

    public static void main(String[] args) {
        menu();
    }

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
                case "1": // ingreso como estudiante:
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
                                1. Incribir materia
                                2. Cancelar materia
                                3. Ver cursos
                                4. Volver
                                """;
                        op1 = JOptionPane.showInputDialog(options1);
                        switch (op1) {
                            case "1":
                                String idSubject = JOptionPane
                                        .showInputDialog("Ingrese el código de la materia: \n" + u.showSubjects());
                                String idCourse = JOptionPane.showInputDialog(
                                        "Ingrese el grupo de la materia: \n" + u.showCoursesOfSubject(idSubject));
                                JOptionPane.showMessageDialog(null, u.registerSubject(idSubject, idCourse, email));
                                break;
                            case "2":
                                String idSubject1 = JOptionPane
                                        .showInputDialog("Ingrese el código de la materia: \n" + u.showSubjects());
                                JOptionPane.showMessageDialog(null, u.cancelSubject(email, idSubject1));
                                break;
                            case "3":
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
                case "2":
                    String emailTeacher = JOptionPane.showInputDialog("Ingrese el email");
                    String passwordTeacher = JOptionPane.showInputDialog("Ingrese la contraseña");
                    u.searchEmailAndPasswordTeacher(emailTeacher, passwordTeacher);
                    break;
                case "3":
                    JOptionPane.showMessageDialog(null, "Cerrando el programa..");
                    break; 
                default:
                    JOptionPane.showMessageDialog(null, "Opción inválida");
                    break;
            }
        } while (!op.equals("3"));
    }
}
