package DS;

public class QueuesCir {
    int size;
    int[] queue;
    int curSize;
    int start;
    int end;
    QueuesCir(int size){
    this.size = size;          // store size
    this.queue = new int[size]; // assign to the class field
    curSize = 0;
    start = -1;
    end = -1;
    }

    void enque(int data){
        if(curSize == size){
            System.out.println("Overflow");
            return;
        }
        if(curSize == 0){
            start ++;
            end++;
        }else{
            end = (end +1)%size;
        }
        queue[end] = data;
        curSize ++;
    }

    int deque(){
        if(curSize == 0){
            System.out.println("Underflow");
            return -1;
        }
        int dq = queue[start];
        if(curSize == 1){
            start = -1;
            end = -1;
        }else{
            start = (start +1)%size;
        }
        curSize --;
        return dq;
    }

    int peek(){
        if(curSize == 0){
            return -1;
        }
        return queue[start];
    }

    int size(){
        return curSize;
    }
     public static void main(String[] args) {
        QueuesCir q = new QueuesCir(2);

        q.enque(10);
        q.enque(20);
        q.enque(30);

        System.out.println("top: " + q.peek());

        q.deque();
        q.deque();
        System.out.println("top: " + q.peek());

        q.enque(40);
        q.enque(50);

        System.out.println("top: " + q.peek());
    }
}
