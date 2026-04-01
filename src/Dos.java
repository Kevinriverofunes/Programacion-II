import java.util.Scanner;

public class Dos {
    public static void main(String[] args) {
        Scanner Leer = new Scanner(System.in);

        System.out.print("Ingrese el primer número:");
        int num1 = Leer.nextInt();
        System.out.print("Ingrese el segundo número:");
        int num2 = Leer.nextInt();
        int suma = num1 + num2;

        System.out.println("La suma es:" + suma);
    }
}