package model;

import java.util.ArrayList;
/**
 * Clase que representa una asignatura en el sistema académico.
 * Contiene información sobre el nombre de la asignatura, su ID, créditos asociados y los cursos relacionados.
 * @author Franckarlos Barbosa
 * @version 1.0
 */

public class Subject {

    /** Nombre de la asignatura */
    String subjectName; 
    /** ID de la asignatura */
    String idSubject; 
    /** Créditos asociados a la asignatura */
    byte credits; 
    /** Lista de cursos relacionados con la asignatura */   
    ArrayList<Course> courses; 

    /**
     * Constructor con parámetros para inicializar la asignatura.
     * @param subjectName Nombre de la asignatura.
     * @param idSubject ID de la asignatura.
     * @param credits Créditos asociados a la asignatura.
     * @param courses Lista de cursos relacionados con la asignatura.
     */
    public Subject(String subjectName,String idSubject,  byte credits, ArrayList<Course> courses ) {
        this.subjectName = subjectName;
        this.idSubject= idSubject; 
        this.credits = credits;
        this.courses = courses; 
    }


    /** Constructor sin parámetros para inicializar la asignatura.*/
    public Subject(){}

    /**
     * Obtiene la lista de cursos relacionados con la asignatura.
     * @return Lista de cursos.
     */
    public ArrayList<Course> getCourses() {
        return courses;
    }

    /**
     * Obtiene el nombre de la asignatura.
     * 
     * @return Nombre de la asignatura.
    */
    public String getSubjectName() {
        return subjectName;
    }
    /**
     * Modifica el nombre de la asignatura.
     * @param subjectName nuevo nombre de la asignatura.
     */
    public void setSubjectName(String subjectName) {
        this.subjectName = subjectName;
    }

    /**
     * Obtiene el ID de la asignatura.
     * @return ID de la asignatura.
     */
    public String getIdSubject() {
        return idSubject;
    }
    /**
     * Establece una lista de cursos para la asignatura.
     * @param courses lista de cursos.
     */
    public void setCourses(ArrayList<Course> courses) {
        this.courses = courses;
    }

    /**
     * Modifica el id de la asignatura.
     * @param idSubject ID de la asignatura.
     */
    public void setIdSubject(String idSubject) {
        this.idSubject = idSubject;
    } 
    
     /** 
      * Muestra el nombre de la asignatura.
     */
    public void showSubject(){
        System.out.println(subjectName);
    }

    /**
     * Obtiene los créditos asociados a la asignatura.
     * @return Créditos asociados a la asignatura.
     */
    public byte getCredits() {
        return credits;
    }    
    /**
     * Muestra los cursos relacionados con la asignatura.   
     * @return String con los cursos de la asignatura.
     */
    public String showCourses(){
        StringBuilder subjectsBuilder = new StringBuilder(); 
        for (Course c : courses) {
            subjectsBuilder.append("Grupo: "+c.getIdCourse()).append("\n"); 
        }
        return subjectsBuilder.toString(); 
    }  
}
