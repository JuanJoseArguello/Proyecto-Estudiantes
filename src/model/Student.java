package model;


import java.time.LocalDate;
import java.util.Date;

public class Student {

    //atributos: 
    private String mail;
    private LocalDate birthDate; 

    //métodos: 
    public String getMail() {
        return mail;
    }
    public void setMail(String mail) {
        this.mail = mail;
    }
    public LocalDate getBirthDate() {
        return birthDate;
    }
    public void setFechaNacimiento(LocalDate birthDate) {
        this.birthDate = birthDate;
    }
}
