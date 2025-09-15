package model;

import java.util.ArrayList;

public class Person {
    // atributos: 
    private String name; // nombre completo
    private String id;
    private String mail;  
    private String password; 
    private ArrayList<Course> courses;

    //constructor: 

    public Person(String name, String id, String mail, String password) {
        this.name = name;
        this.id = id;
        this.mail = mail;
        this.password = password;
    }


    public ArrayList<Course> getCourses() {
        return courses;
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

    public String getPassword() {
        return password;
    }


    public void setPassword(String password) {
        this.password = password;
    } 

    

    

    

    
    
}
