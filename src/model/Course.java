package model;

import java.lang.reflect.Array;
import java.util.ArrayList;

public class Course {
    //atributos: 
    private byte IdCourse; //número de grupo
    private String horario;


    public Course(byte idCourse) {
        IdCourse = idCourse;
    }


    public byte getIdCourse() {
        return IdCourse;
    }


    public String getHorario() {
        return horario;
    } 

    


    
}
