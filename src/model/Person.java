package model;

import java.util.ArrayList;

/**
 * Clase que representa a una persona dentro del sistema.
 * Contiene información básica como nombre, identificación,
 * correo, contraseña y las asignaturas asociadas.
 * 
 * @author Juan Felipe Coronel Chaparro
 * @version 1.0
 */
public class Person {
    // ================== Atributos ==================
    private String name; // nombre completo
    private String id;   // número de identificación
    private String mail; // correo electrónico
    private String password; // contraseña de acceso
    private ArrayList<Subject> subjects = new ArrayList<>(); // lista de materias

    // ================== Constructores ==================

    /**
     * Constructor principal para crear una persona con datos básicos.
     * @param name nombre completo
     * @param id identificación
     * @param mail correo electrónico
     * @param password contraseña
     */
    public Person(String name, String id, String mail, String password) {
        this.name = name;
        this.id = id;
        this.mail = mail;
        this.password = password;
    }

    /**
     * Constructor alternativo para crear una persona con sus materias.
     * @param subjects lista de asignaturas asociadas
     */
    public Person(ArrayList<Subject> subjects) {
        this.subjects = subjects;
    }

    // ================== Getters y Setters ==================

    /**
     * Obtiene la lista de asignaturas.
     * @return lista de objetos Subject
     */
    public ArrayList<Subject> getSubjects() {
        return subjects;
    }

    /**
     * Asigna la lista de asignaturas.
     * @param subjects lista de asignaturas
     */
    public void setSubjects(ArrayList<Subject> subjects) {
        this.subjects = subjects;
    }

    /**
     * Obtiene el nombre de la persona.
     * @return nombre completo
     */
    public String getName() {
        return name;
    }

    /**
     * Modifica el nombre de la persona.
     * @param name nuevo nombre
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Obtiene la identificación de la persona.
     * @return identificación
     */
    public String getId() {
        return id;
    }

    /**
     * Modifica la identificación de la persona.
     * @param id nueva identificación
     */
    public void setId(String id) {
        this.id = id;
    }

    /**
     * Obtiene el correo electrónico.
     * @return correo
     */
    public String getMail() {
        return mail;
    }

    /**
     * Modifica el correo electrónico.
     * @param mail nuevo correo
     */
    public void setMail(String mail) {
        this.mail = mail;
    }

    /**
     * Obtiene la contraseña.
     * @return contraseña
     */
    public String getPassword() {
        return password;
    }

    /**
     * Modifica la contraseña.
     * @param password nueva contraseña
     */
    public void setPassword(String password) {
        this.password = password;
    }

    // ================== Métodos ==================

    /**
     * Devuelve una representación en texto de las asignaturas inscritas.
     * @return nombres de las asignaturas separadas por saltos de línea
     */
    public String showSubjects() {
        StringBuilder subjectsBuilder = new StringBuilder();
        for (Subject subject : subjects) {
            subjectsBuilder.append(subject.getSubjectName()).append("\n");
        }
        return subjectsBuilder.toString();
    }
}