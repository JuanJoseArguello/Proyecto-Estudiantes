package model;


import java.time.LocalDate;
import java.util.ArrayList;

public class Student extends Person{

    //atributos: 
    private LocalDate birthDate; 

    public Student(String name, String id, ArrayList<Course> cursos, String mail, LocalDate birthDate) {
        super(name, id, mail, cursos);
        this.birthDate = birthDate;
    }

    //métodos: 
    public LocalDate getBirthDate() {
        return birthDate;
    }
    public void setBirthDate(LocalDate birthDate) {
        this.birthDate = birthDate;
    }

    
}
