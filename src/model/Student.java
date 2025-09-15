package model;


import java.time.LocalDate;
import java.util.ArrayList;

public class Student extends Person{

    //atributos: 
    private LocalDate birthDate; 

    public Student(String name, String id, String mail,String password, LocalDate birthDate) {
        super(name, id, mail, password);
        this.birthDate = birthDate;
    }

    

    public Student(ArrayList<Subject> subjects) {
        super(subjects);
    }



    //métodos: 
    public LocalDate getBirthDate() {
        return birthDate;
    }
    public void setBirthDate(LocalDate birthDate) {
        this.birthDate = birthDate;
    }

    @Override
    public ArrayList<Subject> getSubjects() {
        // TODO Auto-generated method stub
        return super.getSubjects();
    }



    @Override
    public String showSubjects() {
        // TODO Auto-generated method stub
        return super.showSubjects();
    }

    

    

    



    


    
}
