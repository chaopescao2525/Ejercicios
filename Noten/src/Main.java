import java.util.Scanner;

public class Main{
    public static void main(String[]args){

        Scanner scannern = new Scanner(System.in);

        System.out.println("Geben Sie eine Note ein: ");
        int note = scannern.nextInt();
        
        if(note>=90){
            System.out.println("Sehr gut!");
        }else if(note>=80){
            System.out.println("Gut!");
        }else if(note>=70){
            System.out.println("Befriedigend.");
        }else if(note>=60){
            System.out.println("Ausreichend.");
        }
        else{
            System.out.println("Nicht bestanden.");}
    }
}