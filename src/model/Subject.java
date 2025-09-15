package model;

import java.util.ArrayList;

public class Subject {

    //atributos: 
    String subjectName; 
    String idSubject; 
    byte credits; 
    ArrayList<Course> courses; 

    //constructor: 
    public Subject(String subjectName,String idSubject,  byte credits, ArrayList<Course> courses ) {
        this.subjectName = subjectName;
        this.idSubject= idSubject; 
        this.credits = credits;
        this.courses = courses; 
    }

    //métodos: 
    public ArrayList<Course> getCourses() {
        return courses;
    }

<<<<<<< HEAD
    public String getSubjectName() {
        return subjectName;
    }

    public void setSubjectName(String subjectName) {
        this.subjectName = subjectName;
    }

    public String getIdSubject() {
        return idSubject;
    }

    public void setIdSubject(String idSubject) {
        this.idSubject = idSubject;
=======
    public String getIdSubject() {
        return idSubject;
>>>>>>> 8c6434d420e3d9b88d4f69c892263d6347d15e15
    } 

    
    
    



    
    
}
