package DS;
public class StackAL {
    int maxSize = 10;
    int[] st = new int[maxSize];
    int top = -1;

    void push(int data) {
        if (isFull()) {
            System.out.println("Stack Overflow");
            return;
        }
        top++;
        st[top] = data;
    }

    int peek() {
        if (isEmpty()) {
            System.out.println("Stack empty");
            return -1; // safe return
        }
        return st[top];
    }

    boolean isEmpty() {
        return top == -1;
    }

    boolean isFull() {
        return top == maxSize - 1;
    }

    void pop() {
        if (isEmpty()) {
            System.out.println("Stack empty");
            return;
        }
        top--;
    }

    int size() {
        return top + 1;
    }
}