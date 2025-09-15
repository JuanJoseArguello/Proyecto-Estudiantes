package model;

import java.util.ArrayList;

import model.loaders.StudentLoader;
import model.loaders.SubjectLoader;
import model.loaders.TeacherLoader;

public class University {

    //atributos: 
    ArrayList<Subject> subjects;
    ArrayList<Student> students;
    ArrayList<Teacher> teachers;

    //constructor: 
    public University() {
        
        this.subjects = SubjectLoader.loadSubjects("src/Persistence/Subjects.txt");
        this.students = StudentLoader.loadStudents("src/Persistence/Students.txt"); 
        this.teachers = TeacherLoader.loadTeachers("src/Persistence/Teachers.txt"); 

    } 

    //métodos: 

    public ArrayList<Subject> getSubjects() {
        return subjects;
    }

    public Boolean searchEmailAndPassword(String email, String password){
        for (Student s : students) {
            if (s!=null && s.getMail()==email && s.getPassword()==password) {
                return true; 
            }
        }
        return false; 
    }

    public 

    public void registerCourse(String subject, String idCourse){
        for (Subject s : subjects) {
            if (s.getName()==subject) {
                s.addCourse(idCourse);
                break;
                
            }
            
        }

    }

}
