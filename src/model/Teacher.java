package model;

public class Teacher extends Person{

    //atributos: 
    private String area;

    //contructor: 
    

    //métodos: 
    public String getArea() {
        return area;
    }

    public Teacher(String name, String id, String mail,String password, String area) {
        super(name, id, mail, password);
        this.area = area;
    }

    public void setArea(String area) {
        this.area = area;
    }
}
