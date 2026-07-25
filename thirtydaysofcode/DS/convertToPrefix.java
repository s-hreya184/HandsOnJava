package DS;

import java.util.*;

class Solution {
      static int precedence(char c) {
        switch (c) {
            case '+':
            case '-':
                return 1;
            case '*':
            case '/':
                return 2;
            case '^':
                return 3;
        }
        return -1;
    }
    
    //Convert infix to postfix
    static String infixToPostfix(String s) {
        
    StringBuilder result = new StringBuilder();
    
    Stack<Character> stack = new Stack<>();

    for (int i = 0; i < s.length(); i++) {
         char c = s.charAt(i);

        if (Character.isLetterOrDigit(c)) {
        result.append(c);
        }else if (c == '(') {
            stack.push(c);
        }else if (c == ')') {
            while (!stack.isEmpty() && stack.peek() != '(') {
                result.append(stack.pop());
            }
        stack.pop();
        }else{
        while (!stack.isEmpty() && precedence(stack.peek()) > precedence(c)) {
            result.append(stack.pop());
        }if (c == '^') {
        while (!stack.isEmpty() && precedence(stack.peek()) == precedence(c)) {
            result.append(stack.pop());
         }
        }
        stack.push(c);
    }
    }
 
        // Pop all remaining operators
        while (!stack.isEmpty()) {
            result.append(stack.pop());
        }

        return result.toString();
    }
    
    public static String infixToPrefix(String s) {
        
        StringBuilder sb = new StringBuilder(s);
        
        sb.reverse();
        
        for (int i = 0; i < sb.length(); i++) {
            if (sb.charAt(i) == '(') {
                sb.setCharAt(i, ')');
            } else if (sb.charAt(i) == ')') {
                sb.setCharAt(i, '(');
            }
        }
        
        String reversed = sb.toString();

        String postfix = infixToPostfix(reversed);

        // Step 3: Reverse postfix to get prefix
        return new StringBuilder(postfix).reverse().toString();
    }
    public static void main(String args[]){   
    String infix = "a^b^c";
    System.out.println(infixToPrefix(infix));

    }
}