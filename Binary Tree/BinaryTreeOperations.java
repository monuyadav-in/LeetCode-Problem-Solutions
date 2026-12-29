
class Node {
    int val;
    Node left, right;

    Node(int val) {
        this.val = val;
        this.left = null;
        this.right = null;
    }
}

public class BinaryTreeOperations {

    // Find the Levels of the Binary Tree
    public static int levels(Node root){
        if(root==null) return 0;
        return 1 + Math.max(levels(root.left), levels(root.right));
    }

    // Find the minimum element in a Binary Tree
    public static int findMin(Node root) {
        if (root == null) {
            return Integer.MAX_VALUE;
        }

        int leftMin = findMin(root.left);
        int rightMin = findMin(root.right);

        return Math.min(root.val, Math.min(leftMin, rightMin));
    }

    // Find the maximum element in a Binary Tree
    public static int findMax(Node root) {
        if (root == null) {
            return Integer.MIN_VALUE;
        }

        int leftMax = findMax(root.left);
        int rightMax = findMax(root.right);

        return Math.max(root.val, Math.max(leftMax, rightMax));
    }

    // Calculate the sum of all nodes
    public static int findSum(Node root) {
        if (root == null) {
            return 0;
        }

        return root.val + findSum(root.left) + findSum(root.right);
    }

    // Calculate the total number of nodes
    public static int findSize(Node root) {
        if (root == null) {
            return 0;
        }

        return 1 + findSize(root.left) + findSize(root.right);
    }

    // Display Binary Tree using Preorder Traversal (Root, Left, Right)
    public static void display(Node root) {
        if (root == null) {
            return;
        }

        System.out.print(root.val + " ");
        display(root.left);
        display(root.right);
    }

    public static void main(String[] args) {

        // Create Binary Tree nodes
        Node root = new Node(3);
        Node b = new Node(4);
        Node c = new Node(2);
        Node d = new Node(-1);
        Node e = new Node(1);
        Node f = new Node(6);
        Node g = new Node(9);

        // Connect nodes to build the Binary Tree
        root.left = b;
        root.right = c;

        b.left = d;
        b.right = e;

        c.left = f;
        c.right = g;

        // Display Binary Tree
        System.out.println("Binary Tree (Preorder Traversal):");
        display(root);

        // Perform Binary Tree operations
        System.out.println("\n\nBinary Tree Operations:");
        System.out.println("Size       : " + findSize(root));
        System.out.println("Sum        : " + findSum(root));
        System.out.println("Maximum    : " + findMax(root));
        System.out.println("Minimum    : " + findMin(root));
        System.out.println("Level      : " + levels(root));
    }
}
