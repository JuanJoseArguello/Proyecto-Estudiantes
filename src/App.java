import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        menu(); 
    }

    public static void menu(){
        Scanner sc = new Scanner(System.in); 
        System.out.println("""
                Desea ingresar como: 
                1. Estudiante.
                2. Profesor. 
                3. Cerrar programa.
                """);
        String op = sc.nextLine(); 
        switch (op) {
            case "1":
                    //loginStudent()
                break;
            case "3":
                    //loginTeacher()
                break;
            default:
                break;
        }

    }
}
