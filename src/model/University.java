package model;

import java.util.ArrayList;
import javax.swing.JOptionPane;
import model.loaders.StudentLoader;
import model.loaders.SubjectLoader;
import model.loaders.TeacherLoader;
import model.ErroresUniversidad.MateriaNoExisteException;
import model.ErroresUniversidad.SinMateriasInscritasException;

/**
 * Clase que representa una universidad en el sistema académico.
 * Contiene listas de asignaturas, estudiantes y profesores, y proporciona métodos para gestionar estas entidades.
 * @version 1.0
 * @author Juan Argüello
 */

public class University {

    /** Lista de asignaturas de la universidad */
    ArrayList<Subject> subjects;
    /** Lista de estudiantes de la universidad */
    ArrayList<Student> students;
    /** Lista de profesores de la universidad */
    ArrayList<Teacher> teachers;

    /** 
     * Crea una nueva instancia de Universidad y carga los datos desde archivos.
     */
    public University() {
        this.subjects = SubjectLoader.loadSubjects("src/Persistence/Subjects.txt");
        this.students = StudentLoader.loadStudents("src/Persistence/Students.txt");
        this.teachers = TeacherLoader.loadTeachers("src/Persistence/Teachers.txt");
    }

    /**
     * Método que devuelve la lista de asignaturas de la universidad.
     * 
     * @return Lista de asignaturas de la universidad.
     */
    public ArrayList<Subject> getSubjects() {
        return subjects;
    }
    /** 
     * Verifica si un estudiante con un correo y contraseña existe en la universidad.
     * 
     * @param email Correo del estudiante.
     * @param password Contraseña del estudiante.
     * @return Verdadero si existe, falso en caso contrario.
    */
    public Boolean searchEmailAndPassword(String email, String password) {
        for (Student s : students) {
            if (s != null && s.getMail().equals(email) && s.getPassword().equals(password)) {
                return true;
            }
        }
        return false;
    }
    /** 
     * Verifica si un profesor con un correo y contraseña existe en la universidad.
     * @param email Correo del profesor.
     * @param password Contraseña del profesor.
    */
    public void searchEmailAndPasswordTeacher(String email, String password) {
        for (Teacher t : teachers) {
            if (t.getMail().equals(email) && t.getPassword().equals(password)) {
                javax.swing.JOptionPane.showMessageDialog(null, t.toString());
                return;
            }
        }
        javax.swing.JOptionPane.showMessageDialog(null, "Profesor no encontrado.");
    }
    /** 
     * Obtiene un estudiante por su correo electrónico.
     * @param email Correo electrónico del estudiante.
     * @return Estudiante con el correo electrónico indicado.
    */
    public Student getStudent(String email) {
        for (Student s : students) {
            if (email != null && email.equals(s.getMail())) {
                return s;
            }
        }
        return null;
    }
    /** 
     * Obtiene un profesor por su correo electrónico.
     * @param email Correo electrónico del profesor.
     * @return Profesor con el correo electrónico indicado.
    */
    public Teacher getTeacher(String email) {
        for (Teacher t : teachers) {
            if (email != null && email.equals(t.getMail())) {
                return t;
            }
        }
        return null;
    }
    /**
     * Obtiene una asignatura por su ID.
     * @param idSubject ID de la asignatura.
     * @return Asignatura con el ID indicado.
     */
    public Subject getSubject(String idSubject) {
        for (Subject subject : subjects) {
            if (idSubject != null && idSubject.equals(subject.getIdSubject())) {
                return subject;
            }
        }
        return null;
    }

    /**
     * Registra una materia para un estudiante.
     * Lanza excepción si la materia no existe.
     * @param idSubject ID de la materia.
     * @param idCourse ID del curso.
     * @param email Email del estudiante.
     * @throws MateriaNoExisteException Si la materia no existe.
     * @return Mensaje de confirmación.
     */
    public String registerSubject(String idSubject, String idCourse, String email)
            throws MateriaNoExisteException {
        Subject subject = getSubject(idSubject);
        if (subject == null) {
            throw new MateriaNoExisteException(
                "Materia con código '" + idSubject + "' no existe. Intente de nuevo."
            );
        }
        subject.getCourses().add(getCourse(getSubject(idSubject), idCourse));
        getStudent(email).getSubjects().add(subject);
        return "Materia inscrita";
    }

    /**
     * Obtiene un curso específico de una materia.
     * @param sub Materia de la que se desea obtener el curso.
     * @param idCourse ID del curso que se desea obtener.
     * @return Curso correspondiente al ID proporcionado, o null si no existe.
     */

    public Course getCourse(Subject sub, String idCourse) {
        for (Course course : sub.getCourses()) {
            if (idCourse != null && idCourse.equals(Byte.toString(course.getIdCourse()))) {
                return course;
            }
        }
        return null;
    }

    /**
     * Cancela una materia para un estudiante.
     * Lanza excepción si no hay materias inscritas.
     * @param email Email del estudiante.
     * @param idSubject ID de la materia a cancelar.        
     * @throws SinMateriasInscritasException Si no hay materias inscritas.
     * @return Mensaje de confirmación.
     */
    public String cancelSubject(String email, String idSubject)
            throws SinMateriasInscritasException {
        Student estudiante = getStudent(email);
        if (estudiante.getSubjects().isEmpty()) {
            throw new SinMateriasInscritasException(
                "No tienes materias inscritas, no puedes cancelar ninguna."
            );
        }
        estudiante.getSubjects().remove(getSubject(idSubject));
        return "Materia cancelada";
    }

    /**
     * Muestra las materias de un estudiante.
     * @param email Email del estudiante.
     * @return String con las materias del estudiante.
     */
    public String showSubjectsStudents(String email) {
        return getStudent(email).showSubjects();
    }

    public String showSubjects() {
        StringBuilder subjectsBuilder = new StringBuilder();
        for (Subject subject : subjects) {
            subjectsBuilder.append(subject.getSubjectName())
                .append("| ID: " + subject.getIdSubject() + "| creditos: " + subject.getCredits() + " ")
                .append("\n");
        }
        return subjectsBuilder.toString();
    }

    /**
     * Muestra los cursos de una materia específica.
     * Lanza excepción si la materia no existe.
     * @param idSubject ID de la materia.
     * @throws MateriaNoExisteException Si la materia no existe.
     * @return String con los cursos de la materia.
     */
    public String showCoursesOfSubject(String idSubject) throws MateriaNoExisteException{
         if (getSubject(idSubject) == null) {
            throw new MateriaNoExisteException(
                "Materia con código '" + idSubject + "' no existe. Intente de nuevo."
            );
        }
        return getSubject(idSubject).showCourses();
    }
    /**
     * Muestra las materias inscritas de un estudiante.
     * @param email Email del estudiante.
     * @return String con las materias inscritas del estudiante.
     */

    public String showRegisterSubjects(String email) {
        StringBuilder subjectsBuilder = new StringBuilder();
        for (Subject sub : getStudent(email).getSubjects()) {
            subjectsBuilder.append(sub.getSubjectName() + " Grupo: "
                    + sub.getCourses().get(1).getIdCourse())
                    .append("\n");
        }
        return subjectsBuilder.toString();
    }
}
