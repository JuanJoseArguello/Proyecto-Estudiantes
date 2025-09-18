package model;

import java.time.LocalDate;
import java.util.ArrayList;
import model.ErroresUniversidad.SinMateriasInscritasException; //  Import correcto de la excepción interna

public class Student extends Person {

    // Atributos
    private LocalDate birthDate;

    // Constructor
    public Student(String name, String id, String mail, String password, LocalDate birthDate) {
        super(name, id, mail, password);
        this.birthDate = birthDate;
    }

    // Getter y Setter para birthDate
    public LocalDate getBirthDate() {
        return birthDate;
    }

    public void setBirthDate(LocalDate birthDate) {
        this.birthDate = birthDate;
    }

    // Sobrescribir métodos de Person para las materias
    @Override
    public ArrayList<Subject> getSubjects() {
        return super.getSubjects();
    }

    @Override
    public String showSubjects() {
        return super.showSubjects();
    }

    /**
     * Cancela una materia específica del estudiante.
     *
     * @param materia Materia a cancelar.
     * @throws SinMateriasInscritasException Si el estudiante no tiene materias inscritas.
     */
    public void cancelarMateria(Subject materia) throws SinMateriasInscritasException {
        if (getSubjects().isEmpty()) { // Usamos el getter en lugar del campo directo
            throw new SinMateriasInscritasException(
                "No tienes materias inscritas, no puedes cancelar ninguna."
            );
        }
        getSubjects().remove(materia); // Usamos el getter para eliminar la materia
    }
}


    

    

    

    



    


    

