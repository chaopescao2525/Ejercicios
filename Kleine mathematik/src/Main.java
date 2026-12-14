public static void main(String[]args){

    int a = 15;
    int b = 4;

    int suma=0, resta =0, multiplicacion =0, resto;
    double division;

    suma=a+b; resta=a-b; multiplicacion=a*b; resto= a%b;
    division = (double)a/b;

    System.out.println("suma: " + suma + "\nresta: " + resta + "\nmultiplicacion: " + multiplicacion + "\nresto: " + resto + "\ndivision: " + division);
}