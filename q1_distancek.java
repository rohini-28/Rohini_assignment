class Node {
    int data;
    Node left;
    Node right;

    Node(int data) {
        this.data = data;
        this.left = null;
        this.right = null;
    }
}

public class DistanceK {

    // function to print nodes at distance k
    static void printNodesAtK(Node root, int k) {
        // if tree is empty
        if (root == null) return;

        // if we reached required level
        if (k == 0) {
            System.out.print(root.data + " ");
            return;
        }

        // go left and right by reducing k
        printNodesAtK(root.left, k - 1);
        printNodesAtK(root.right, k - 1);
    }

    public static void main(String[] args) {
        // creating tree manually
        Node root = new Node(1);
        root.left = new Node(2);
        root.right = new Node(3);
        root.left.left = new Node(4);
        root.left.right = new Node(5);

        int k = 2;

        System.out.print("Nodes at distance " + k + ": ");
        printNodesAtK(root, k);
    }
}