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

    public String getIdSubject() {
        return idSubject;
    } 

    
    
    



    
    
}
