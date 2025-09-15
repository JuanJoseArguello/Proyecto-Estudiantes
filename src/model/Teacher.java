package model;

import java.util.ArrayList;

public class Teacher extends Person{

    //atributos: 
    private String area;

    //contructor: 
    

    //métodos: 
    public String getArea() {
        return area;
    }

    public Teacher(String name, String id, String mail, ArrayList<Course> cursos, String area) {
        super(name, id, mail, cursos);
        this.area = area;
    }

    public void setArea(String area) {
        this.area = area;
    }
}
