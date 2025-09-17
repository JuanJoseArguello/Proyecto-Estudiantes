import java.util.Scanner;

import javax.swing.JOptionPane;

import model.University;

public class App {
    private static University u = new University(); 
    public static void main(String[] args) {
        menu(); 
    }

    public static void menu(){
        String options = """
                Eliga como desea ingresar: 
                1. Como estudiante. 
                2. Como profesor. 
                3. Salir. 
                """;
        String op = JOptionPane.showInputDialog(options); 
        switch (op) {
            case "1":
                String email = JOptionPane.showInputDialog("Ingrese el email"); 
                String password = JOptionPane.showInputDialog("Ingrese la contraseña"); 
                u.searchEmailAndPassword(email, password); 
                break;
            case "2":
                String emailTeacher = JOptionPane.showInputDialog("Ingrese el email"); 
                String passwordTeacher = JOptionPane.showInputDialog("Ingrese la contraseña"); 
                u.searchEmailAndPasswordTeacher(emailTeacher, passwordTeacher); 
                break;
            default:
                break;
        }
    }
}
