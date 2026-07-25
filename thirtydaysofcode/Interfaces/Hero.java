package Interfaces;
public class Hero implements Characters{
    public String weapon = "lightsaver";
        @Override
        public void attack() {
           System.out.println("Hero Attacks!");
        }
    
        @Override
        public void heal() {
            System.out.println("Hero Heals!");
        }
    }