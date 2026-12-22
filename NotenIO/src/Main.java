void main(){
    IO.println("Geben Sie eine Note ein: ");

    int note = Integer.parseInt(IO.readln());
    if(note>=90){
        IO.println("Sehr gut!!");
    }else if(note>=80){
        IO.println("Gut!");
        }else if(note>=70){
        IO.println("Befriedigend.");
        }else if(note>=60){
        IO.println("Ausreichend.");
        }
        else{
            IO.println("Nicht bestanden.");
        }
}