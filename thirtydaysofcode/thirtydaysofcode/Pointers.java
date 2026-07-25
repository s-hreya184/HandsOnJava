package thirtydaysofcode;
//pointers- variables that store the address to other varaibles in memory.
//like lattitude-longitude
//Aliases
import static thirtydaysofcode.HairColor.*;
public class Pointers {
    
    HairColor hairColor = BLACK;//set it to certain colors.
    //Enums- a special datatype that allows a varaible to be one of a set of predefined constants.
    public Pointers(){

    }
    public static void main(String[] args) {
        Pointers peterParker = new Pointers();
        Pointers spiderMan = peterParker;
        peterParker.hairColor = BROWN;
        System.out.println("Hair colour of SPIDERMAN is:" +spiderMan.hairColor);
    }
}
