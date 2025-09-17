package model;

public class Teacher extends Person {
    private String area;

    public Teacher(String name, String id, String mail, String password, String area) {
        super(name, id, mail, password);
        this.area = area;
    }

    public String getArea() {
        return area;
    }

    public void setArea(String area) {
        this.area = area;
    }

    @Override
    public String toString() {
        return "Profesor:\n" +
                "Nombre: " + getName() + "\n" +
                "ID: " + getId() + "\n" +
                "Correo: " + getMail() + "\n" +
                "Materia: " + area;
    }

}
