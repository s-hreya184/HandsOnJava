import java.util.*;

public class dictionary {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        BST tree = new BST();
        int choice;
        do {
            System.out.println("\nMenu:");
            System.out.println("1. Create");
            System.out.println("2. Display");
            System.out.println("3. Search");
            System.out.println("4. Update");
            System.out.println("5. Delete");
            System.out.println("6. Exit");
            System.out.print("Enter the choice of operation: ");
            while (!sc.hasNextInt()) {
                System.out.print("Please enter a valid number: ");
                sc.next();
            }
            choice = sc.nextInt();
            switch (choice) {
                case 1:
                    tree.create();
                    break;
                case 2:
                    tree.inOrder();
                    tree.postOrder();
                    break;
                case 3:
                    tree.search();
                    break;
                case 4:
                    tree.update();
                    break;
                case 5:
                    tree.delete();
                    break;
                case 6:
                    System.out.println("Exiting...");
                    break;
            }
        } while (choice != 6);
        sc.close();
    }
}

class BST {
    Scanner sc = new Scanner(System.in);
    static class Node {
        String keyword;
        String meaning;
        Node left, right;

        Node(String keyword, String meaning) {
            this.keyword = keyword;
            this.meaning = meaning;
        }
    }

    Node root;


    Node accept() {
        sc.nextLine();
        String keyword;
        do {
            System.out.print("Enter keyword: ");
            keyword = sc.nextLine();
            if (keyword.isEmpty()) {
                System.out.println("Keyword cannot be empty.");
            }
        } while (keyword.isEmpty());

        String meaning;
        do {
            System.out.print("Enter meaning: ");
            meaning = sc.nextLine();
            if (meaning.isEmpty()) {
                System.out.println("Meaning cannot be empty.");
            }
        } while (meaning.isEmpty());


        return new Node(keyword, meaning);
    }

    public void create() {
        System.out.println("Welcome to your dictionary!");
        int choice;

        do {
            Node newNode = accept();

            root = insert(root, newNode);

            System.out.print("Do you want to continue adding words? (1 for yes / 0 for no): ");

            while (!sc.hasNextInt()) {
                System.out.print("Please enter 1 or 0: ");
                sc.next();
            }

            choice = sc.nextInt();

        } while (choice == 1);
    }

    Node insert(Node current, Node newNode) {

        if (current == null)
            return newNode;
        int cmp = newNode.keyword.compareToIgnoreCase(current.keyword);
        if (cmp < 0) {
            current.left = insert(current.left, newNode);
        } else if (cmp > 0) {
            current.right = insert(current.right, newNode);
        } else {
            System.out.println("Duplicate keyword");
        }
        return current;
    }

    public void inOrder() {
        System.out.println("\nDictionary Contents:");
        inOrderTraversal(root);
    }

    private void inOrderTraversal(Node node) {
        if (node != null) {
            inOrderTraversal(node.left);
            System.out.println("Keyword: " + node.keyword + " | Meaning: " + node.meaning);
            inOrderTraversal(node.right);
        }
    }

    public void postOrder() {
        System.out.println("\nDictionary Contents:");
        postOrderTraversal(root);
    }

    private void postOrderTraversal(Node node) {
        if (node != null) {
            postOrderTraversal(node.left);
            postOrderTraversal(node.right);
            System.out.println("Keyword: " + node.keyword + " | Meaning: " + node.meaning);
        }
    }

    public void search() {
        sc.nextLine();
        System.out.print("Enter keyword to search: ");
        String key = sc.nextLine();

        Node result = searchNode(root, key);
        if (result != null) {
            System.out.println("Found! Keyword: " + result.keyword + " | Meaning: " + result.meaning);
        } else {
            System.out.println("Keyword not found.");
        }
    }

    private Node searchNode(Node node, String key) {
        while (node != null) {
            int cmp = key.compareToIgnoreCase(node.keyword);
            if (cmp == 0)
                return node;
            node = (cmp < 0) ? node.left : node.right;
        }
        return null;
    }


    public void update() {
        sc.nextLine();
        System.out.print("Enter keyword to update: ");
        String key = sc.nextLine();

        Node node = searchNode(root, key);
        if (node != null) {
            System.out.print("Update keyword or meaning? ");
            String field = sc.nextLine();

            if (field.equalsIgnoreCase("keyword")) {
                System.out.print("Enter new keyword: ");
                node.keyword = sc.nextLine();

            } else if (field.equalsIgnoreCase("meaning")) {
                System.out.print("Enter new meaning: ");
                node.meaning = sc.nextLine();

            } else {
                System.out.println("Invalid option.");
            }
        } else {
            System.out.println("Keyword not found.");
        }
    }

   public void delete() {
    // Assuming 'sc' (Scanner) is available to read input
    System.out.print("Enter keyword to delete: ");
    String key = sc.nextLine().trim();
    root = deleteNode(root, key);
    
    System.out.println("Node Deleted");

}


    Node deleteNode(Node node, String key) {
    // 1. Base Case: The node is not found
    if (node == null){
        System.out.println("Node Not Found");
        return null;
    }
    // Compare the key to be deleted with the current node's keyword
    int cmp = key.compareToIgnoreCase(node.keyword);

    // 2. Search Case: Traverse down the tree
    if (cmp < 0) {
        // Key is smaller, go left
        node.left = deleteNode(node.left, key);
    } else if (cmp > 0) {
        // Key is larger, go right
        node.right = deleteNode(node.right, key);
    } else {
        // 3. Deletion Case: The node to delete is found

        // Case A: Node has 0 or 1 child (simplified)
        if (node.left == null) {
            // Returns right child (0 children if right is null, 1 child otherwise)
            return node.right;
        }
        if (node.right == null) {
            // Returns left child (1 child)
            return node.left;
        }

        // Case B: Node has 2 children
        // i. Find the Inorder Successor (smallest in the right subtree)
        Node successor = findMin(node.right);

        // ii. Copy the successor's data to this node
        node.keyword = successor.keyword;
        node.meaning = successor.meaning;

        // iii. Recursively delete the successor node from the right subtree
        node.right = deleteNode(node.right, successor.keyword);
    }
    return node;
}

     Node findMin(Node node) {
    if (node == null) return null; 
    while (node.left != null)
        node = node.left;
    return node;
}
}
