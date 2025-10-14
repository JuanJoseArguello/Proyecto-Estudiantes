

package model.loaders;
import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.time.DateTimeException;
import java.time.LocalDate;
import java.util.ArrayList;

import javax.swing.JOptionPane;

import model.Student;

/**
 * Clase que carga a los estudiantes desde Persistence/Students.txt
 * @autor Juan José Argüello
 * @version 1.0
 */

public class StudentLoader {

    /**
     * Lee el txt de estudiantes y lo guarda en un array    
     * @param ruta del txt.
     * @return un arraylist de objetos Student
     */
    public static ArrayList<Student> loadStudents(String pathFile){
        ArrayList<Student> students = new ArrayList<>(); 
        
        try (BufferedReader br = new BufferedReader(new FileReader(pathFile))) {

            for (int i = 1; i < br.readLine().length(); i++) {
                String[] values = br.readLine().split(","); 
                String name = values[0]; 
                String id = values[1];
                String mail = values[2]; 
                String password = values[3]; 
                LocalDate birthDate= LocalDate.parse(values[4]); 
                students.add(new Student(name, id, mail, password,  birthDate)); 
            }
            
        } catch (FileNotFoundException e) {
            JOptionPane.showMessageDialog(null, "Archivo no encontrado: "+e.getMessage());
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, "Error leyendo el archivo en estudiante: "+e.getMessage());
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Error de formato numérico en estudiante: "+e.getMessage());
        } catch (DateTimeException e) {
            JOptionPane.showMessageDialog(null, "Error de formato de fecha en estudiante: "+e.getMessage());
        } catch (SecurityException se) {
            JOptionPane.showMessageDialog(null, "Permiso denegado al leer el archivo: " + se.getMessage());
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error inesperado: "+e.getMessage());
        }
        return students; 
    } 
}