package thirtydaysofcode;

import java.util.*;

public class LL {
    public static void main(String[] args) {
        LinkedList<String> list = new LinkedList<>();
        list.addFirst("a");
        list.addFirst("is");
        list.addLast("List");
        list.addFirst("This");
      
        System.out.println(list + " Size: " + list.size());

             Collections.reverse(list);
             System.out.println(list + " Size: " + list.size());
             
        for(int i=0; i<list.size(); i++){
            System.out.print(list.get(i)+ "-->");
        }
        System.out.println("Null");

        list.removeFirst();
        list.removeLast();
              
        System.out.println(list + " Size: " + list.size());

        list.remove(0);

              
        System.out.println(list + " Size: " + list.size());
         
    
    }
}
