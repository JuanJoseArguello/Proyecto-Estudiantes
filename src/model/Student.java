package model;

import java.time.LocalDate;
import java.util.ArrayList;
import model.ErroresUniversidad.SinMateriasInscritasException; // Import correcto de la excepción interna

/**
 * Clase que representa a un estudiante de la universidad.
 * Hereda de {@link Person} y agrega la información de la fecha de nacimiento.
 * 
 * Permite gestionar las materias inscritas y cancelarlas.
 * 
 * @author Juan Felipe Coronel Chaparro
 * @version 1.0
 */
public class Student extends Person {

    // ================== Atributos ==================
    private LocalDate birthDate; // Fecha de nacimiento del estudiante

    // ================== Constructor ==================

    /**
     * Crea un nuevo estudiante con sus datos básicos y fecha de nacimiento.
     * 
     * @param name nombre completo
     * @param id identificación
     * @param mail correo electrónico
     * @param password contraseña
     * @param birthDate fecha de nacimiento
     */
    public Student(String name, String id, String mail, String password, LocalDate birthDate) {
        super(name, id, mail, password);
        this.birthDate = birthDate;
    }

    // ================== Getters y Setters ==================

    /**
     * Obtiene la fecha de nacimiento del estudiante.
     * @return fecha de nacimiento
     */
    public LocalDate getBirthDate() {
        return birthDate;
    }

    /**
     * Modifica la fecha de nacimiento del estudiante.
     * @param birthDate nueva fecha de nacimiento
     */
    public void setBirthDate(LocalDate birthDate) {
        this.birthDate = birthDate;
    }

    // ================== Métodos heredados ==================

    /**
     * Obtiene la lista de materias inscritas por el estudiante.
     * @return lista de materias
     */
    @Override
    public ArrayList<Subject> getSubjects() {
        return super.getSubjects();
    }

    /**
     * Muestra los nombres de las materias inscritas.
     * @return nombres de materias en formato texto
     */
    @Override
    public String showSubjects() {
        return super.showSubjects();
    }

    // ================== Métodos propios ==================

    /**
     * Cancela una materia específica del estudiante.
     *
     * @param materia Materia a cancelar
     * @throws SinMateriasInscritasException Si el estudiante no tiene materias inscritas
     */
    public void cancelarMateria(Subject materia) throws SinMateriasInscritasException {
        if (getSubjects().isEmpty()) {
            throw new SinMateriasInscritasException(
                "No tienes materias inscritas, no puedes cancelar ninguna."
            );
        }
        getSubjects().remove(materia);
    }
}