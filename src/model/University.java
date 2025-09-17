package model;

import java.util.ArrayList;

import javax.swing.JOptionPane;

import model.loaders.StudentLoader;
import model.loaders.SubjectLoader;
import model.loaders.TeacherLoader;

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
            if (s != null && s.getMail().equals(email)  && s.getPassword().equals(password)) {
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

     public String registerSubject(String idSubject, String idCourse, String email){
        Subject subject = new Subject();
        subject = getSubject(idSubject); //extrea la materia de la subjects y la guarda; 
        subject.getCourses().add(getCourse(getSubject(idSubject), idCourse)); // se añade a la matería el curso deseado 
        getStudent(email).getSubjects().add(subject); //guarda esa materia en subjects de Student
        return "Materia inscrita"; 
    }

    public Course getCourse(Subject sub, String idCourse) {
        for (Course course : sub.getCourses()) {
            if (idCourse != null && idCourse.equals(Byte.toString(course.getIdCourse()))) {
                return course;
            }
        }
        return null;
    }

    public String cancelSubject(String email, String idSubject){
        getStudent(email).getSubjects().remove(getSubject(idSubject)); 
        return "Materia cancelada"; 
    }

    public String showSubjectsStudents(String email) {
        return getStudent(email).showSubjects();
    }   

    public String showSubjects(){
        StringBuilder subjectsBuilder = new StringBuilder(); 
        for (Subject subject : subjects) {
            subjectsBuilder.append(subject.getSubjectName()).append("| ID: "+subject.getIdSubject()+"| creditos: "+subject.getCredits()+" ").append("\n"); 
        }
        return subjectsBuilder.toString(); 
    }  

    public String showCoursesOfSubject(String idSubject){
        return getSubject(idSubject).showCourses(); 
    }  

    public static void main(String[] args) {
        University u = new University(); 
        JOptionPane.showMessageDialog(null, u.showSubjects(), null, 0);
    }

    public String showRegisterSubjects(String email){
        StringBuilder subjectsBuilder = new StringBuilder(); 
        for (Subject sub : getStudent(email).getSubjects()) {
            subjectsBuilder.append(sub.getSubjectName()+" Grupo: "+sub.getCourses().get(1).getIdCourse()).append("\n"); 
        }
        return subjectsBuilder.toString(); 
    }

}
