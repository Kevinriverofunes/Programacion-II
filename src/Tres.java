import java.util.Scanner;

public class Tres {
    public static void main(String[] args) {
        Scanner Leer = new Scanner(System.in);

        System.out.print("Ingrese el año actual:");
        int actual = Leer.nextInt();
        System.out.print("Ingrese su año de nacimiento:");
        int nacimiento = Leer.nextInt();
        int edad;
        edad = actual - nacimiento;

        System.out.println("Tu edad es:" + edad);
    }
}