package model;

import java.util.ArrayList;

public class Subject {

    //atributos: 
    String subjectName; 
    byte credits; 
    ArrayList<Course> courses; 

    //constructor: 
    public Subject(String subjectName, byte credits, ArrayList<Course> courses ) {
        this.subjectName = subjectName;
        this.credits = credits;
        this.courses = courses; 
    }

    //métodos: 
    public ArrayList<Course> getCourses() {
        return courses;
    } 

    
    



    
    
}
