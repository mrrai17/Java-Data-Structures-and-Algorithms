package Trees;



public class MirrorTree {

    public static class Node{
        int data;
        Node left;
        Node right;

        public Node(int data){
            this.data = data;
        }
    }
    public static void main(String[] args) {
        Node root = new Node(17);
        Node a = new Node(1);
        Node b = new Node(2);
        Node c = new Node(3);
        Node d = new Node(4);
        Node e = new Node(5);
        Node f = new Node(6);
        Node g = new Node(73);
        Node h = new Node(10);
        root.left = a;
        root.right = b;
        a.left = c;
        a.right = d;
        b.left = e;
        b.right = f;
        f.right = g;
        c.right = h;

        // Printing original tree
        System.out.println("Original Tree:");
        preorder(root);

        // Mirroring the tree
        mirror(root);

        // Printing mirrored tree
        System.out.println("\nMirror Tree:");
        preorder(root);

    }

    public static void mirror(Node root){
        if(root == null) return;

        Node temp = root.left;
        root.left = root.right;
        root.right = temp;
        mirror(root.left);
        mirror(root.right);
    }

    public static void preorder(Node root) {

        if (root == null) {
            return;
        }

        System.out.print(root.data + " ");

        preorder(root.left);
        preorder(root.right);
    }
}
