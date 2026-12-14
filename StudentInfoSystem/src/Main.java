import java.util.Scanner;

public class Main{
    public static void main(String[]args){

        Scanner nscanner = new Scanner(System.in);

        System.out.println("Wie heissen Sie?: ");
        String name = nscanner.nextLine();

        System.out.println("Wie alt sind Sie?: ");
        int alter = nscanner.nextInt();

        nscanner.nextLine();

        System.out.println("Geben Sie Ihre Matrikelnummer ein: ");
        String nummer = nscanner.nextLine();

        System.out.println("Geben Sie die erste Note ein: ");
        double note1 = nscanner.nextDouble();

        System.out.println("Geben Sie die zweite Note ein: ");
        double note2 = nscanner.nextDouble();

        System.out.println("Geben Sie die dritte Note ein: ");
        double note3 = nscanner.nextDouble();

        double media = (note1 + note2 + note3)/3;

        System.out.println("Student: "+ name+" ("+ alter +")" +
                "\nMatrikelnummer: "+nummer+
                "\nDurchschnitt: "+media);
    }
}