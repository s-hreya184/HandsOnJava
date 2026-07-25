package DS;
import java.util.Scanner;
public class StackDS {
    private static class Node {
        char data;
        Node next;

        Node(char data) {
            this.data = data;
            next = null;
        }
    }

    static class Stack {
        public static Node head = null;
        public void push(char data) {
            Node newNode = new Node(data);

            if(head == null) {
                head = newNode;
                return;
            }
            newNode.next = head;
            //new head
            head = newNode;
        }

        public boolean isEmpty() {
            return head == null;
        }

        public char pop() {
            if(isEmpty()) {
                return '0';
            }
            Node top = head;
            head = head.next;
            return top.data;
        }

        public char peek() {
            if(isEmpty()) {
                return '0';
            }
            Node top = head;
            return top.data;
        }
    }

    public static void main(String args[]) {
        Stack stack = new Stack();
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter an expression: ");
        String s = sc.nextLine();

       boolean balanced = true;  // track validity

        for(int i = 0; i < s.length(); i++){
            if(s.charAt(i) == '(' || s.charAt(i) == '{' || s.charAt(i) == '['){
                stack.push(s.charAt(i));
            }
            else if (s.charAt(i) == ')' || s.charAt(i) == '}' || s.charAt(i) == ']'){
                if(stack.isEmpty()){
                    balanced = false;
                    break;
                }
                char ch = (char) stack.pop();
                if(s.charAt(i) == ')' && ch != '(' ||
                   s.charAt(i) == '}' && ch != '{' ||
                   s.charAt(i) == ']' && ch != '['){
                    balanced = false;
                    break;
                }
            }
        }

        if(!stack.isEmpty()){
            balanced = false;
        }

        // print only once
        if(balanced){
            System.out.println("true");
        } else {
            System.out.println("false");
        }
    }
}
    