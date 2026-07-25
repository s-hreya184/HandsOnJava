package DS;
import java.util.*;

public class Hashmpp {
   
    public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter the length of array: ");
    int n = sc.nextInt();
    int[] arr = new int[n];
    for(int i = 0; i<n; i++){
        System.out.println("Enter: ");
    arr[i] = sc.nextInt();
    }
     Map<Integer, Integer> mpp = new HashMap<>();
    //pre compute
    for(int i = 0; i<n; i++){
    int key = arr[i];
    mpp.put(key,mpp.getOrDefault(key,0)+1);
    }
    System.out.println("Enter the number of queries: ");
    int q = sc.nextInt();
    while(q-- >0){
    System.out.println("Enter: ");
    int number = sc.nextInt();
    //fetch
    System.out.println(mpp.getOrDefault(number, 0));
    }
    }
}


