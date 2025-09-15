package model.loaders;
import java.io.BufferedReader;
import java.io.FileReader;
import java.lang.reflect.Array;
import java.time.LocalDate;
import java.util.ArrayList;

import model.Course;
import model.Subject;

public class SubjectLoader {
    public static ArrayList<Subject> loadSubjects(String pathFile){
        ArrayList<Subject> subjects = new ArrayList<>(); 
        
        try (BufferedReader br = new BufferedReader(new FileReader(pathFile))) {
            String line; 
            while ((line = br.readLine())!= null) {
                String[] values = line.split(","); 
                String subjectName = values[0]; 
                byte credits = Byte.parseByte(values[1]);
                Course course = new Course(Byte.parseByte(values[2])); //últimos valores del txt son para el array de cursos
                Course course1 = new Course(Byte.parseByte(values[3])); 
                ArrayList<Course> courses = new ArrayList<>(); 
                courses.add(course); 
                courses.add(course); 
                subjects.add(new Subject(subjectName, credits, courses)); 
            }
            
        } catch (Exception e) {
            System.out.println("Error leyendo el archivo: "+e.getMessage());
        }
        return subjects; 
    }
}
