import java.util.Scanner;

public class Main{
    public static void main(String[]args){

        Scanner nscanner = new Scanner(System.in);



       System.out.println("Geben Sie die erste Zahl ein: ");
       int zahl1 = nscanner.nextInt();

       System.out.println("Geben Sie den zweiten Zahl ein: ");
       int zahl2 = nscanner.nextInt();

        int summe = zahl1 + zahl2, differenz = zahl1-zahl2, produkt= zahl1*zahl2, rest= zahl1 % zahl2;
        double division = (double)zahl1/zahl2;

        System.out.print("Summe: "+ summe +
                "\nDifferenz: "+ differenz +
                "\nProdukt: "+ produkt +
                "\nDivision: "+ division +
                "\nRest: "+ rest);
    }
}