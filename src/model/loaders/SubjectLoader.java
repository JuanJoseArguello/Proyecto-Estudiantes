package model.loaders;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.lang.reflect.Array;
import java.time.DateTimeException;
import java.time.LocalDate;
import java.util.ArrayList;

import javax.swing.JOptionPane;

import model.Course;
import model.Subject;

/**
 * Clase que carga a las materias desde Persistence/Subjects.txt
 * 
 * @autor Juan José Argüello
 * @version 1.0
 */

public class SubjectLoader {
    /**
     * Lee el txt de materias y lo guarda en un array
     * 
     * @param ruta del txt.
     * @return un arraylist de objetos Subject
     */
    public static ArrayList<Subject> loadSubjects(String pathFile) {
        ArrayList<Subject> subjects = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(pathFile))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] values = line.split(",");
                String subjectName = values[0];
                String idSubject = values[1];
                byte credits = Byte.parseByte(values[2]);
                Course course = new Course(Byte.parseByte(values[3])); // últimos valores del txt son para el array de
                                                                       // cursos
                Course course1 = new Course(Byte.parseByte(values[4]));
                ArrayList<Course> courses = new ArrayList<>();
                courses.add(course);
                courses.add(course1);
                subjects.add(new Subject(subjectName, idSubject, credits, courses));
            }

        } catch (FileNotFoundException e) {
            JOptionPane.showMessageDialog(null, "Archivo no encontrado: " + e.getMessage());
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, "Error leyendo el archivo en materia: " + e.getMessage());
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Error de formato numérico en materia: " + e.getMessage());
        } catch (SecurityException se) {
            JOptionPane.showMessageDialog(null, "Permiso denegado al leer el archivo: " + se.getMessage());
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error inesperado: " + e.getMessage());
        }
        return subjects;
    }
}
