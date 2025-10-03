package model;

import java.util.ArrayList;
import javax.swing.JOptionPane;
import model.loaders.StudentLoader;
import model.loaders.SubjectLoader;
import model.loaders.TeacherLoader;
import model.ErroresUniversidad.MateriaNoExisteException;
import model.ErroresUniversidad.SinMateriasInscritasException;

public class University {

    // atributos:
    ArrayList<Subject> subjects;
    ArrayList<Student> students;
    ArrayList<Teacher> teachers;

    // constructor:
    public University() {
        this.subjects = SubjectLoader.loadSubjects("src/Persistence/Subjects.txt");
        this.students = StudentLoader.loadStudents("src/Persistence/Students.txt");
        this.teachers = TeacherLoader.loadTeachers("src/Persistence/Teachers.txt");
    }

    // métodos:

    public ArrayList<Subject> getSubjects() {
        return subjects;
    }

    public Boolean searchEmailAndPassword(String email, String password) {
        for (Student s : students) {
            if (s != null && s.getMail().equals(email) && s.getPassword().equals(password)) {
                return true;
            }
        }
        return false;
    }

    public void searchEmailAndPasswordTeacher(String email, String password) {
        for (Teacher t : teachers) {
            if (t.getMail().equals(email) && t.getPassword().equals(password)) {
                javax.swing.JOptionPane.showMessageDialog(null, t.toString());
                return;
            }
        }
        javax.swing.JOptionPane.showMessageDialog(null, "Profesor no encontrado.");
    }

    public Student getStudent(String email) {
        for (Student s : students) {
            if (email != null && email.equals(s.getMail())) {
                return s;
            }
        }
        return null;
    }

    public Teacher getTeacher(String email) {
        for (Teacher t : teachers) {
            if (email != null && email.equals(t.getMail())) {
                return t;
            }
        }
        return null;
    }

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
