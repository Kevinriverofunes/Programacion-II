import java.util.Scanner;

public class Cuatro {
    public static void main(String[] args) {
        Scanner Leer = new Scanner(System.in);

        System.out.print("Ingrese la base:");
        double base = Leer.nextDouble();
        System.out.print("Ingrese la altura:");
        double altura = Leer.nextDouble();
        double area = base * altura;

        System.out.println("El area es:" + area);
    }
}