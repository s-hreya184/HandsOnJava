package DS;
import java.util.*;
public class Hashing {
    public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter the String: ");
    String s = sc.nextLine();
    //pre compute
    int[] hash = new int[26];
    for(int i = 0; i < s.length(); i++){
    hash[s.charAt(i) - 'a'] += 1;
    }

    System.out.println("Enter the number of queries: ");
    int q = sc.nextInt();
    for(int i = 1; i <= q; i++){
    System.out.println("Enter: ");
    char c = sc.next().charAt(0);
    //fetch
    System.out.println(hash['c' - 'a']);
    }
    }
}
