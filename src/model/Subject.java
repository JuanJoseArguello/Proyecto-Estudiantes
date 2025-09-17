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

    public Subject(){}

    //métodos: 
    public ArrayList<Course> getCourses() {
        return courses;
    }


    public String getSubjectName() {
        return subjectName;
    }

    public void setSubjectName(String subjectName) {
        this.subjectName = subjectName;
    }

    public String getIdSubject() {
        return idSubject;
    }

    public void setCourses(ArrayList<Course> courses) {
        this.courses = courses;
    }

    public void setIdSubject(String idSubject) {
        this.idSubject = idSubject;
    } 

    public void showSubject(){
        System.out.println(subjectName);
    }

    public byte getCredits() {
        return credits;
    }    
    
    public String showCourses(){
        StringBuilder subjectsBuilder = new StringBuilder(); 
        for (Course c : courses) {
            subjectsBuilder.append("Grupo: "+c.getIdCourse()).append("\n"); 
        }
        return subjectsBuilder.toString(); 
    }  
}
