package model;
/** 
 * Clase que representa a un profesor en el sistema académico.
 * @author Franckarlos Barbosa
 * @version 1.0
*/
public class Teacher extends Person {
    /** Area de estudio del profesor */
    private String area;
    /**
     * Constructor con parámetros para inicializar un profesor.
     * @param name nombre del profesor
     * @param id ID del profesor
     * @param mail correo del profesor
     * @param password contraseña del profesor
     * @param area  area de estudio del profesor
     */
    public Teacher(String name, String id, String mail, String password, String area) {
        super(name, id, mail, password);
        this.area = area;
    }

    /** 
     * obtiene el área de estudio del profesor.
     * 
     * @return área de estudio del profesor.
    */
    public String getArea() {
        return area;
    }
    /** 
     * modifica el área de estudio del profesor.
     * 
     * @param area nueva área de enseñanza del profesor.
    */
    public void setArea(String area) {
        this.area = area;
    }
    /** 
     * Representación en cadena del objeto Profesor.
     * 
     * @return Cadena con la información de el profesor.
    */
    @Override
    public String toString() {
        return "Profesor:\n" +
                "Nombre: " + getName() + "\n" +
                "ID: " + getId() + "\n" +
                "Correo: " + getMail() + "\n" +
                "Materia: " + area;
    }

}
