package thirtydaysofcode;

public class exception2 {
    public static final double tooHot = 185;
    public static final double tooCold = 160;

    /**
     * @param cocoaTemp
     * @throws TooHotException 
     * @throws TooColdException 
     */
    public static void drinkHotChocolate(double cocoaTemp) throws TooHotException, TooColdException {
        if (cocoaTemp >= tooHot) {
            throw new TooHotException(); 
        } else if (cocoaTemp <= tooCold) {
            throw new TooColdException(); 
        }
    }

    public static void main(String[] args) {
        double CurrentCocoaTemp = 110;
        try {
            drinkHotChocolate(CurrentCocoaTemp); 
            System.out.println("Okay");  
        } catch (TooColdException e1) {
            System.out.println("Too Cold");
        } catch (TooHotException e2) {
            System.out.println("Too Hot");
        }
    }
}

// Updated Exception Hierarchy
class TooColdException extends TemperatureException {
}

class TooHotException extends TemperatureException {
}

class TemperatureException extends Exception { // Fixed inheritance
}