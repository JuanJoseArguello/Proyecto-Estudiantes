package model.loaders;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileNotFoundException;  
import java.io.IOException;          
import java.util.ArrayList;

import javax.swing.JOptionPane;     

import model.Teacher;

/** Cargador de profesores desde un archivo txt 
 * @autor Juan José Argüello
 * @version 1.0
*/
public class TeacherLoader {

    /** Carga los profesores desde un archivo txt
     * @param pathFile ruta del archivo
     * @return lista de profesores cargados
     */
    public static ArrayList<Teacher> loadTeachers(String pathFile) {
        ArrayList<Teacher> teachers = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(pathFile))) { 
            String line;
            while ((line = br.readLine()) != null) {
                try {
                    String[] values = line.split(",");

                    if (values.length < 5) {
                        throw new ArrayIndexOutOfBoundsException("Línea incompleta: faltan datos del profesor.");
                    }

                    String name = values[0];
                    String id = values[1];
                    String mail = values[2];
                    String password = values[3];
                    String area = values[4];

                    teachers.add(new Teacher(name, id, mail, password, area));

                } catch (ArrayIndexOutOfBoundsException e) {
                    JOptionPane.showMessageDialog(
                        null,
                        "Línea del archivo con datos incompletos.\n" + e.getMessage(), 
                        "Error de formato en archivo de profesores",
                        JOptionPane.WARNING_MESSAGE
                    );

                } catch (NullPointerException e) {
                    JOptionPane.showMessageDialog(
                        null,
                        "Valor nulo encontrado al procesar profesor.\n" + e.getMessage(),
                        "Error de dato nulo",
                        JOptionPane.WARNING_MESSAGE
                    );
                }
            }

        } catch (FileNotFoundException e) {
            JOptionPane.showMessageDialog(
                null,
                "No se encontró el archivo de profesores.\nVerifica la ruta: " + pathFile,
                "Archivo no encontrado",
                JOptionPane.ERROR_MESSAGE
            );

        } catch (IOException e) {
            JOptionPane.showMessageDialog(
                null,
                "Error al leer el archivo de profesores.\n" + e.getMessage(),
                "Error de lectura",
                JOptionPane.ERROR_MESSAGE
            );

        } catch (Exception e) {
            JOptionPane.showMessageDialog(
                null,
                "Error inesperado procesando el archivo de profesores.\n" + e.getMessage(),
                "Error desconocido",
                JOptionPane.ERROR_MESSAGE
            );
        }

        return teachers;
    }
}
