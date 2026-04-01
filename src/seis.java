import java.util.Scanner;

public class seis {
    public static void main(String[] args) {
        Scanner Leer = new Scanner(System.in);

        System.out.print("Precio p1: ");
        double p1 = Leer.nextDouble();

        System.out.print("Precio p2: ");
        double p2 = Leer.nextDouble();

        System.out.print("Precio p3: ");
        double p3 = Leer.nextDouble();
        double total = p1 + p2 + p3;
        double totalConIVA = total * 1.22;
        System.out.println("Total con iva: " + totalConIVA);
    }
}