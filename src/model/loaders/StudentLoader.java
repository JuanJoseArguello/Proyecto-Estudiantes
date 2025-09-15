package model.loaders;
import java.io.BufferedReader;
import java.io.FileReader;
import java.time.LocalDate;
import java.util.ArrayList;

import model.Student;

public class StudentLoader {
    public static ArrayList<Student> loadStudents(String pathFile){
        ArrayList<Student> students = new ArrayList<>(); 
        
        try (BufferedReader br = new BufferedReader(new FileReader(pathFile))) {
            String line; 
            while ((line = br.readLine())!= null) {
                String[] values = line.split(","); 
                String name = values[0]; 
                String id = values[1];
                String mail = values[2]; 
                String password = values[3]; 
                LocalDate birthDate= LocalDate.parse(values[4]); 
                

                students.add(new Student(name, id, mail, password,  birthDate)); 
            }
            
        } catch (Exception e) {
            System.out.println("Error leyendo el archivo en estudiante: "+e.getMessage());
        }
        return students; 
    }
}