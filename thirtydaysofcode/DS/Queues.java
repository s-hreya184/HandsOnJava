package DS;
//fifo- first in first out
//enque- put in the queue
//deque- remove from the queue after fifo
//peek- first one waiting the longest
public class Queues {
    static class Q {
        int[] queue;
        int front, rear;
        int maxq;

        // Constructor
        Q(int size) {
            maxq = size;
            queue = new int[maxq];
            front = 0;
            rear = -1;
        }

        // Check if queue is empty
        boolean empty() {
            return (front > rear);
        }

        // Check if queue is full
        boolean isFull() {
            return (rear == maxq-1);
        }

        // Enqueue operation
        void enque(int x) {
            if (isFull()) {
                System.out.println("Queue Overflow!");
                return;
            }
            queue[++rear] = x;
        }

        // Dequeue operation
        int deque() {
            if (empty()) {
                System.out.println("Queue Underflow!");
                return -1;
            }
            return queue[front++];
        }

        // Display front and rear elements
        void displayFrontRear() {
            if (empty()) {
                System.out.println("Queue is empty!");
                return;
            }
            System.out.println("Front: " + queue[front] + ", Rear: " + queue[rear]);
        }

        // Display queue elements
        void display() {
            if (empty()) {
                System.out.println("Queue is empty!");
                return;
            }
            System.out.print("Queue is: ");
            for (int i = front; i <= rear; i++) {
                System.out.print(queue[i] + " ");
            }
            System.out.println();
        }
    }

    // Driver code
    public static void main(String[] args) {
        Q q = new Q(10);

        q.enque(10);
        q.enque(20);
        q.enque(30);

        q.display();
        q.displayFrontRear();

        System.out.println("Dequeued: " + q.deque());
        q.display();

        q.enque(40);
        q.enque(50);

        q.display();
        q.displayFrontRear();
    }
}