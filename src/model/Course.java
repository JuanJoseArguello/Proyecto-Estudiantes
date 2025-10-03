package model;
/**
 * clase que representa el Curso 
 * @autor Juan José Argüello
 * @version 1.0
 */


public class Course {
    //atributos: 
    private byte IdCourse; //número de grupo
    private String horario;

    /**
     * Constructor de la clase
     * @param id del curso
     */
    public Course(byte idCourse) {
        IdCourse = idCourse;
    }

    /**
     * Metodo para conocer el id
     * @return id del curso
     */
    public byte getIdCourse() {
        return IdCourse;
    }

    /**
     * Metodo para conocer el horario
     * @return horario del curso
     */
    public String getHorario() {
        return horario;
    } 

    


    
}
