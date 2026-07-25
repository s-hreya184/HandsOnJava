package Interfaces;

import java.util.Random;

public class Interface {
public static Characters summonCharacter(){
    Random rand = new Random();
    if(Math.abs(rand.nextInt() ) % 2 == 0){
    return new Enemy();
    }
    else{
        return new Hero();
    }
}
public static void main(String[] args) {
    Enemy thanos = new Enemy();
    Hero ironMan = new Hero();
    thanos.attack();
    ironMan.attack();
    thanos.heal();
    ironMan.heal();
    
}
}
