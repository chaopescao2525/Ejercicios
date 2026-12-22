import java.util.Scanner;

public class Main{
    public static void main(String[]args){
        Scanner nscanner = new Scanner(System.in);

        System.out.println("Geben Sie die erste Zahl ein: ");
        int num1 = nscanner.nextInt();

        System.out.println("Geben Sie die zweite Zahl ein: ");
        int num2 = nscanner.nextInt();

        if(num1>num2){
            System.out.println("Die erste Zahl ist groesser!");
        }else if(num1<num2){
            System.out.println("Die erste Zahl ist kleiner!");
        }else{
            System.out.println("Beide Zahlen sind gleih!!");
        }
    }

}