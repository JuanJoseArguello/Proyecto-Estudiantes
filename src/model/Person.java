package model;

import java.util.ArrayList;

public class Person {
    // atributos: 
    private String name; // nombre completo
    private String id;
    private String mail;  
    private ArrayList<Course> cursos;

    //constructor: 
    public Person(String name, String id, String mail, ArrayList<Course> cursos) {
        this.name = name;
        this.id = id;
        this.mail = mail;
        this.cursos = cursos;
    }


    public ArrayList<Course> getCursos() {
        return cursos;
    }


    public String getName() {
        return name;
    }


    public void setName(String name) {
        this.name = name;
    }


    public String getId() {
        return id;
    }


    public void setId(String id) {
        this.id = id;
    }


    public String getMail() {
        return mail;
    }


    public void setMail(String mail) {
        this.mail = mail;
    }


    public void setCursos(ArrayList<Course> cursos) {
        this.cursos = cursos;
    } 

    

    

    
    
}
