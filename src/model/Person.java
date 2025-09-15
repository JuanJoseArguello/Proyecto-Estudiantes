package model;

import java.util.ArrayList;

public class Person {
    // atributos: 
    private String name; // nombre completo
    private String id; 
    private ArrayList<Course> cursos;

    //constructor: 
    public Person(String name, String id, ArrayList<Course> cursos) {
        this.name = name;
        this.id = id;
        this.cursos = cursos;
    }

    public ArrayList<Course> getCursos() {
        return cursos;
    } 

    

    
    
}
