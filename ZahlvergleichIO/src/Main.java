void main(){
    IO.println("Geben Sie die erste Zahl ein: ");
    int zahl1 = Integer.parseInt(IO.readln());

    IO.println("Geben Sie die zweiten Zahl ein: ");
    int zahl2= Integer.parseInt(IO.readln());

    if(zahl1>zahl2){
        IO.println("Die erste Zahl ist groesser.");
    }else if(zahl1<zahl2){
        IO.println("Die erste Zahl ist kleiner.");
    }else{
        IO.println("Beide Zahlen sind gleich!!");
    }

}
