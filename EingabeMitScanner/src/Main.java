import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Name: ");
        String name = scanner.nextLine();

        System.out.println("Wie alt bist du?: ");
        int alt = scanner.nextInt();

        System.out.println("Wie gross bist du?: ");
        double grosse = scanner.nextDouble();


        System.out.println("Name: " + name + "\nAlter: " + alt + "\nGroesse: " + grosse);

    }
}