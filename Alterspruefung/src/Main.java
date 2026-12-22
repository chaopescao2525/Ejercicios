import java.util.Scanner;

public class Main{
    public static void main(String[]args){

        Scanner nscanner = new Scanner (System.in);

        System.out.println("Geben Sie Ihre Alter ein: ");
        int alter = nscanner.nextInt();

        if (alter >= 18 ){
            System.out.print("Du bist Volljaerig");
        }else{
            System.out.print("Du bist Mindjaerig");
        }
    }
}