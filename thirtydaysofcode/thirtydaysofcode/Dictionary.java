package thirtydaysofcode;
import java.util.HashMap;
import java.util.Map;
public class Dictionary {
    public static void main(String[] args){
       Map<String, String> myMap = new HashMap<>();
       myMap.put("Monday","Lundi");
       myMap.put("Tuesday","Mardi");
       myMap.put("Wednesday","Mercredi");
       myMap.put("Thursday","Jeudi");
       myMap.put("Friday","Vendredi"); 
       myMap.put("Saturday","Samedi"); 
       myMap.put("Sunday","Dimanche"); 
       //print out all keys
       System.out.println(myMap.keySet());
       //print out all values
       System.out.println(myMap.values());
       //get values
       System.out.println(myMap.get("Monday"));
        //print size
        System.out.println(myMap.size());
        
    }
}
