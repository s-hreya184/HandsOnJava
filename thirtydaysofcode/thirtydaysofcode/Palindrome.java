package thirtydaysofcode;
import java.util.*;
import java.util.Stack;

import java.util.LinkedList;

class Queues {
    LinkedList<Character> queue;

    public Queues() {
        queue = new LinkedList<>();
    }

    void enqueue(Character ch) {
        queue.add(ch);
    }

    Character dequeue() {
        return queue.removeFirst();
    }
}

public class Palindrome {
    Stack<Character> stack = new Stack<>();
    Queues numberQueue = new Queues();

    void pushCharacter(char ch) {
        stack.push(ch);
    }

    char popCharacter() {
        return stack.pop();
    }

    void enqueueCharacter(char ch) {
        numberQueue.enqueue(ch);
    }
    char dequeueCharacter() {
        return numberQueue.dequeue();
    }

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        String input = scan.nextLine();
        scan.close();

        // Convert input String to an array of characters:
        char[] s = input.toCharArray();

        // Create a Solution object:
        Palindrome p = new Palindrome();

        // Enqueue/Push all chars to their respective data structures:
        for (char c : s) {
            p.pushCharacter(c);
            p.enqueueCharacter(c);
        }

        // Pop/Dequeue the chars at the head of both data structures and compare them:
        boolean isPalindrome = true;
        for (int i = 0; i < s.length/2; i++) {
            if (p.popCharacter() != p.dequeueCharacter()) {
                isPalindrome = false;                
                break;
            }
        }

        //Finally, print whether string s is palindrome or not.
        System.out.println( "The word, " + input + ", is " 
                           + ( (!isPalindrome) ? "not a palindrome." : "a palindrome." ) );
    }
}