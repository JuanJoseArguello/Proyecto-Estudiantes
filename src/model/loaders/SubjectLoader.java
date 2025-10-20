package model.loaders;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import javax.swing.JOptionPane;
import model.Subject;
import model.Course;

/** Cargador de materias desde un archivo txt 
 * @autor Juan José Argüello
 * @version 1.0
*/
public class SubjectLoader {

    /** Carga las materias desde un archivo txt
     * @param pathFile ruta del archivo
     * @return lista de materias cargadas
     */
    public static ArrayList<Subject> loadSubjects(String pathFile) {
        ArrayList<Subject> subjects = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(pathFile))) {
            String line;

            while ((line = br.readLine()) != null) {
                if (line.trim().isEmpty()) continue; // Ignorar lineas vacias

                String[] values = line.split(",");
                if (values.length < 3) continue; // Debe tener al menos nombre, id y creditos

                String subjectName = values[0].trim();
                String idSubject = values[1].trim();
                byte credits = Byte.parseByte(values[2].trim());

                // Crear lista de cursos a partir del resto de valores
                ArrayList<Course> courses = new ArrayList<>();
                for (int i = 3; i < values.length; i++) {
                    try {
                        byte idCourse = Byte.parseByte(values[i].trim());
                        courses.add(new Course(idCourse));
                    } catch (NumberFormatException e) {
                        // Ignorar si algun curso no es numero
                    }
                }

                // Crear objeto Subject y agregarlo
                Subject subject = new Subject(subjectName, idSubject, credits, courses);
                subjects.add(subject);
            }

        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, "Error leyendo archivo de materias: " + e.getMessage());
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error inesperado: " + e.getMessage());
        }

        return subjects;
    }
}

