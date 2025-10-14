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
<<<<<<< HEAD
 * Contiene listas de asignaturas, estudiantes y profesores, y proporciona
 * métodos para gestionar estas entidades.
 * 
=======
 * Contiene listas de asignaturas, estudiantes y profesores, y proporciona métodos para gestionar estas entidades.
>>>>>>> 791e0326afe69a23e898676e00a6e1a6252ed1c2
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

<<<<<<< HEAD
    /**
=======
    /** 
>>>>>>> 791e0326afe69a23e898676e00a6e1a6252ed1c2
     * Crea una nueva instancia de Universidad y carga los datos desde archivos.
     */
    public University() {
        try {
            this.subjects = SubjectLoader.loadSubjects("src/Persistence/Subjects.txt");
            this.students = StudentLoader.loadStudents("src/Persistence/Students.txt");
            this.teachers = TeacherLoader.loadTeachers("src/Persistence/Teachers.txt");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error al cargar datos de la universidad: " + e.getMessage(),
                    "Error de carga", JOptionPane.ERROR_MESSAGE);
            this.subjects = new ArrayList<>();
            this.students = new ArrayList<>();
            this.teachers = new ArrayList<>();
        }

    }

    /**
     * Método que devuelve la lista de asignaturas de la universidad.
     * 
     * @return Lista de asignaturas de la universidad.
     */
    public ArrayList<Subject> getSubjects() {
        return subjects;
    }
<<<<<<< HEAD

    /**
     * Verifica si un estudiante con un correo y contraseña existe en la
     * universidad.
     * 
     * @param email    Correo del estudiante.
     * @param password Contraseña del estudiante.
     * @return Verdadero si existe, falso en caso contrario.
     */
=======
    /** 
     * Verifica si un estudiante con un correo y contraseña existe en la universidad.
     * 
     * @param email Correo del estudiante.
     * @param password Contraseña del estudiante.
     * @return Verdadero si existe, falso en caso contrario.
    */
>>>>>>> 791e0326afe69a23e898676e00a6e1a6252ed1c2
    public Boolean searchEmailAndPassword(String email, String password) {
        try {
            for (Student s : students) {
                if (s != null && s.getMail().equals(email) && s.getPassword().equals(password)) {
                    return true;
                }
            }
        } catch (NullPointerException e) {
            JOptionPane.showMessageDialog(
                    null,
                    "Error al buscar estudiante: dato nulo encontrado.",
                    "Error de datos",
                    JOptionPane.WARNING_MESSAGE);
        }
        return false;
    }
<<<<<<< HEAD

    /**
     * Verifica si un profesor con un correo y contraseña existe en la universidad.
     * 
     * @param email    Correo del profesor.
     * @param password Contraseña del profesor.
     */
=======
    /** 
     * Verifica si un profesor con un correo y contraseña existe en la universidad.
     * @param email Correo del profesor.
     * @param password Contraseña del profesor.
    */
>>>>>>> 791e0326afe69a23e898676e00a6e1a6252ed1c2
    public void searchEmailAndPasswordTeacher(String email, String password) {
        try {
            for (Teacher t : teachers) {
                if (t.getMail().equals(email) && t.getPassword().equals(password)) {
                    JOptionPane.showMessageDialog(null, t.toString());
                    return;
                }
            }
            JOptionPane.showMessageDialog(null, "Profesor no encontrado.");
        } catch (NullPointerException e) {
            // ⭐ Manejo de error si la lista de profesores está vacía o algún dato es nulo
            JOptionPane.showMessageDialog(
                    null,
                    "No se pudo acceder a los datos del profesor.",
                    "Error de datos",
                    JOptionPane.WARNING_MESSAGE);
        }
    }
<<<<<<< HEAD

    /**
     * Obtiene un estudiante por su correo electrónico.
     * 
     * @param email Correo electrónico del estudiante.
     * @return Estudiante con el correo electrónico indicado.
     */
=======
    /** 
     * Obtiene un estudiante por su correo electrónico.
     * @param email Correo electrónico del estudiante.
     * @return Estudiante con el correo electrónico indicado.
    */
>>>>>>> 791e0326afe69a23e898676e00a6e1a6252ed1c2
    public Student getStudent(String email) {
        try {
            for (Student s : students) {
                if (email != null && email.equals(s.getMail())) {
                    return s;
                }
            }
        } catch (NullPointerException e) {
            JOptionPane.showMessageDialog(
                    null,
                    "Lista de estudiantes no inicializada o dato nulo.",
                    "Error de acceso a datos",
                    JOptionPane.WARNING_MESSAGE);
        }
        return null;
    }
<<<<<<< HEAD

    /**
     * Obtiene un profesor por su correo electrónico.
     * 
     * @param email Correo electrónico del profesor.
     * @return Profesor con el correo electrónico indicado.
     */
=======
    /** 
     * Obtiene un profesor por su correo electrónico.
     * @param email Correo electrónico del profesor.
     * @return Profesor con el correo electrónico indicado.
    */
>>>>>>> 791e0326afe69a23e898676e00a6e1a6252ed1c2
    public Teacher getTeacher(String email) {
        try {
            for (Teacher t : teachers) {
                if (email != null && email.equals(t.getMail())) {
                    return t;
                }
            }
        } catch (NullPointerException e) {
            JOptionPane.showMessageDialog(
                    null,
                    "Lista de profesores no inicializada o dato nulo.",
                    "Error de acceso a datos",
                    JOptionPane.WARNING_MESSAGE);
        }
        return null;
    }
<<<<<<< HEAD

    /**
     * Obtiene una asignatura por su ID.
     * 
=======
    /**
     * Obtiene una asignatura por su ID.
>>>>>>> 791e0326afe69a23e898676e00a6e1a6252ed1c2
     * @param idSubject ID de la asignatura.
     * @return Asignatura con el ID indicado.
     */
    public Subject getSubject(String idSubject) {
        try {
            for (Subject subject : subjects) {
                if (idSubject != null && idSubject.equals(subject.getIdSubject())) {
                    return subject;
                }
            }
        } catch (NullPointerException e) {
            JOptionPane.showMessageDialog(
                    null,
                    "Lista de materias no inicializada o dato nulo.",
                    "Error de acceso a datos",
                    JOptionPane.WARNING_MESSAGE);
        }
        return null;
    }

    /**
     * Registra una materia para un estudiante.
     * Lanza excepción si la materia no existe.
     * 
     * @param idSubject ID de la materia.
     * @param idCourse  ID del curso.
     * @param email     Email del estudiante.
     * @throws MateriaNoExisteException Si la materia no existe.
     * @return Mensaje de confirmación.
     */
    public String registerSubject(String idSubject, String idCourse, String email)
            throws MateriaNoExisteException {
        try {
            Subject subject = getSubject(idSubject);
            if (subject == null) {
                throw new MateriaNoExisteException(
                        "Materia con código '" + idSubject + "' no existe. Intente de nuevo.");
            }
            subject.getCourses().add(getCourse(getSubject(idSubject), idCourse));
            getStudent(email).getSubjects().add(subject);
            return "Materia inscrita";
        } catch (NullPointerException e) {
            JOptionPane.showMessageDialog(
                    null,
                    "Estudiante o materia nula al intentar registrar.",
                    "Error al registrar materia",
                    JOptionPane.WARNING_MESSAGE);
        } catch (IndexOutOfBoundsException e) {
            JOptionPane.showMessageDialog(
                    null,
                    "Índice fuera de rango al acceder a la lista de cursos.",
                    "Error de índice",
                    JOptionPane.WARNING_MESSAGE);
        }
        return "No se pudo registrar la materia.";
    }

    /**
     * Obtiene un curso específico de una materia.
     * 
     * @param sub      Materia de la que se desea obtener el curso.
     * @param idCourse ID del curso que se desea obtener.
     * @return Curso correspondiente al ID proporcionado, o null si no existe.
     */

    public Course getCourse(Subject sub, String idCourse) {
        try {
            for (Course course : sub.getCourses()) {
                if (idCourse != null && idCourse.equals(Byte.toString(course.getIdCourse()))) {
                    return course;
                }
            }
        } catch (NullPointerException e) {
            JOptionPane.showMessageDialog(
                    null,
                    "La materia no tiene cursos cargados.",
                    "Error de curso",
                    JOptionPane.WARNING_MESSAGE);
        }
        return null;
    }

    /**
     * Cancela una materia para un estudiante.
     * Lanza excepción si no hay materias inscritas.
     * 
     * @param email     Email del estudiante.
     * @param idSubject ID de la materia a cancelar.
     * @throws SinMateriasInscritasException Si no hay materias inscritas.
     * @return Mensaje de confirmación.
     */
    public String cancelSubject(String email, String idSubject)
            throws SinMateriasInscritasException {
        try {
            Student estudiante = getStudent(email);
            if (estudiante.getSubjects().isEmpty()) {
                throw new SinMateriasInscritasException(
                        "No tienes materias inscritas, no puedes cancelar ninguna.");
            }
            estudiante.getSubjects().remove(getSubject(idSubject));
            return "Materia cancelada";
        } catch (NullPointerException e) {
            JOptionPane.showMessageDialog(
                    null,
                    "Estudiante o lista de materias nula.",
                    "Error al cancelar materia",
                    JOptionPane.WARNING_MESSAGE);
        } catch (IndexOutOfBoundsException e) {
            JOptionPane.showMessageDialog(
                    null,
                    "Índice fuera de rango al eliminar materia.",
                    "Error de índice",
                    JOptionPane.WARNING_MESSAGE);
        }
        return "No se pudo cancelar la materia.";
    }

    /**
     * Muestra las materias de un estudiante.
     * 
     * @param email Email del estudiante.
     * @return String con las materias del estudiante.
     */
    public String showSubjectsStudents(String email) {
        try {
            return getStudent(email).showSubjects();
        } catch (NullPointerException e) {
            JOptionPane.showMessageDialog(
                    null,
                    "Estudiante nulo o sin materias inscritas.",
                    "Error al mostrar materias",
                    JOptionPane.WARNING_MESSAGE);
        }
        return "Sin materias disponibles.";
    }

    public String showSubjects() {
        try {
            StringBuilder subjectsBuilder = new StringBuilder();
            for (Subject subject : subjects) {
                subjectsBuilder.append(subject.getSubjectName())
                        .append("ID: " + subject.getIdSubject() + " créditos: " + subject.getCredits() + " ")
                        .append("\n");
            }
            return subjectsBuilder.toString();
        } catch (NullPointerException e) {
            JOptionPane.showMessageDialog(
                    null,
                    "No hay materias cargadas en la universidad.",
                    "Error al mostrar materias",
                    JOptionPane.WARNING_MESSAGE);
        }
        return "Sin materias cargadas.";
    }

    /**
     * Muestra los cursos de una materia específica.
     * Lanza excepción si la materia no existe.
     * 
     * @param idSubject ID de la materia.
     * @throws MateriaNoExisteException Si la materia no existe.
     * @return String con los cursos de la materia.
     */
    public String showCoursesOfSubject(String idSubject) throws MateriaNoExisteException {
        try {
            if (getSubject(idSubject) == null) {
                throw new MateriaNoExisteException(
                        "Materia con código '" + idSubject + "' no existe. Intente de nuevo.");
            }
            return getSubject(idSubject).showCourses();
        } catch (NullPointerException e) {
            JOptionPane.showMessageDialog(
                    null,
                    "Materia o lista de cursos nula.",
                    "Error al mostrar cursos",
                    JOptionPane.WARNING_MESSAGE);
        }
        return "Sin cursos disponibles.";
    }

    /**
     * Muestra las materias inscritas de un estudiante.
     * 
     * @param email Email del estudiante.
     * @return String con las materias inscritas del estudiante.
     */

    public String showRegisterSubjects(String email) {
        try {
            StringBuilder subjectsBuilder = new StringBuilder();
            for (Subject sub : getStudent(email).getSubjects()) {
                subjectsBuilder.append(sub.getSubjectName() + " Grupo: "
                        + sub.getCourses().get(1).getIdCourse())
                        .append("\n");
            }
            return subjectsBuilder.toString();
        } catch (IndexOutOfBoundsException e) {
            JOptionPane.showMessageDialog(
                    null,
                    "Índice fuera de rango al acceder a la lista de cursos.",
                    "Error de índice",
                    JOptionPane.WARNING_MESSAGE);
        } catch (NullPointerException e) {
            JOptionPane.showMessageDialog(
                    null,
                    "Estudiante o materia nula.",
                    "Error al mostrar materias inscritas",
                    JOptionPane.WARNING_MESSAGE);
        }
        return "Sin materias inscritas.";
    }
}