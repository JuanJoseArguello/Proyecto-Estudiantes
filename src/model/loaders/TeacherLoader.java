package model.loaders;
import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;

import model.Teacher;

public class TeacherLoader {
    public static ArrayList<Teacher> loadTeachers(String pathFile){
        ArrayList<Teacher> teachers = new ArrayList<>(); 
        
        try (BufferedReader br = new BufferedReader(new FileReader(pathFile))) {
            String line; 
            while ((line = br.readLine())!= null) {
                String[] values = line.split(","); 
                String name = values[0]; 
                String id = values[1];
                String mail = values[2]; 
                String password = values[3]; 
                String area= values[4]; 
                

                teachers.add(new Teacher(name, id, mail, password, area)); 
            }
            
        } catch (Exception e) {
            System.out.println("Error leyendo el archivo: "+e.getMessage());
        }
        return teachers; 
    }
}
