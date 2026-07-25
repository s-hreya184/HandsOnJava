package Interfaces;

public class Enemy implements Characters{
public String weapon = "lightsaver";
    @Override
    public void attack() { 
       System.out.println("Enemy Attacks!");
    }

    @Override
    public void heal() {
        System.out.println("Enemy Heals!");
    }
    public void weaponDraw(){
        System.out.println("draw out weapon");
    }
}
