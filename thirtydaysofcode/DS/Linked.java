package DS;
class Linked {
    Node head;
    private int size;

    Linked() {
        this.size = 0;
    }

    class Node {
        String data;
        Node next;

        Node(String data) {
            this.data = data;
            this.next = null;
            size++;
        }
    }

    // add- first, last
    public void addFirst(String val) {

        // Create a new box
        Node newNode = new Node(val);
        // for empty list the new node is the head
        if (head == null) {
            head = newNode;
            return;
        }
        // for an existing ll the newnode should point to the initial head, now new node is the first node
        newNode.next = head;
        // change head to the first node- new node
        head = newNode;
    }

    public void addLast(String data) {
        Node newNode = new Node(data);
        if (head == null) {
            head = newNode;
            return;
        }
        // temporary node to traverse the ll, just like head it points to the first ele
        Node curNode = head;

        while (curNode.next != null) {
            curNode = curNode.next;
        }
        // curNode ka next is null now
        curNode.next = newNode;

    }

    public void add(String val, int index) {
        if (index == 0) {
            addFirst(val);
            return;
        }
        if (index == size) {
            addLast(val);
            return;
        }
        Node newNode = new Node(val);

        Node currNode = head;
        for (int i = 1; i < index; i++) {
            currNode = currNode.next;
        }
        newNode.next = currNode.next;
        currNode.next = newNode;
        size++;
    }

    public void printList() {
        if (head == null) {
            System.out.println("list is empty");
            return;
        }
        Node curNode = head;
        while (curNode != null) {
            System.out.print(curNode.data + "---->");
            curNode = curNode.next;
        }
        System.out.println("Null");
    }

    // delete first
    public void deleteFirst() {
        if (head == null) {
            System.out.println("list is empty");
            return;
        }
        head = head.next;
        size--;
    }

    // delete last
    public void deletelast() {
        if (head == null) {
            System.out.println("list is empty");
            return;
        }
        size--;
        if (head.next == null) {
            head = null;
            return;
        }
        Node secondLast = head;
        Node lastNode = head.next;
        while (lastNode.next != null) {
            lastNode = lastNode.next;
            secondLast = secondLast.next;
        }
        secondLast.next = null;
    }

    public int getSize() {
        return size;
    }

    public void reverseIterate() {
        Node prevNode = head;
        Node curNode = head.next;

        if (head == null || head.next == null) {
            return;
        }

        while (curNode != null) {
            Node nextNode = curNode.next;

            curNode.next = prevNode;

            // update
            prevNode = curNode;
            curNode = nextNode;

        }
        head.next = null;
        head = prevNode;
    }

    public Node reverseRecursive(Node head) {
        if (head == null || head.next == null) {
            return head;
        }
        Node newHead = reverseRecursive(head.next);
        head.next.next = head;
        head.next = null;

        return newHead;

    }

    public static void main(String args[]) {
        Linked list = new Linked();
        list.addFirst("a");
        list.addFirst("is");

        list.addLast("list");

        list.addFirst("This");
        list.printList();

        list.add("Ho", 3);
        list.printList();

        list.deleteFirst();
        list.printList();

        list.deletelast();
        list.printList();

        System.out.println("Size: \n " + list.getSize());

        list.reverseIterate();
        list.printList();

        list.head = list.reverseRecursive(list.head);
        list.printList();

    }
}