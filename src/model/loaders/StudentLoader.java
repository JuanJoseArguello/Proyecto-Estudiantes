package model.loaders;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;
import javax.swing.JOptionPane;
import model.Student;

/** Cargador de estudiantes desde un archivo txt 
 * @autor Juan José Argüello
 * @version 1.0
*/

public class StudentLoader {

    /** Carga los estudiantes desde un archivo txt
     * @param pathFile ruta del archivo
     * @return lista de estudiantes cargados
     */
    public static ArrayList<Student> loadStudents(String pathFile) {
        ArrayList<Student> students = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(pathFile))) {
            String line;

            // Saltar la primera linea (cabecera)
            line = br.readLine();

            // Leer el resto de lineas
            while ((line = br.readLine()) != null) {
                if (line.trim().isEmpty()) continue;

                String[] values = line.split(",");
                if (values.length < 5) {
                    JOptionPane.showMessageDialog(null, "Linea invalida en Students.txt: " + line);
                    continue;
                }

                String name = values[0].trim();
                String id = values[1].trim();
                String mail = values[2].trim();
                String password = values[3].trim();
                LocalDate birthDate = LocalDate.parse(values[4].trim());

                students.add(new Student(name, id, mail, password, birthDate));
            }

        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, "Error leyendo el archivo de estudiantes: " + e.getMessage());
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error inesperado: " + e.getMessage());
        }

        return students;
    }
}

