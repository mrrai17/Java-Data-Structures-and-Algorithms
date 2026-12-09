package Trees;

public class BasicImplementation {
    public static class Node{
        int data;
        Node left;
        Node right;
        public Node(int data){
            this.data = data;
        }
    }
    public static void display(Node root){
        if(root == null) return;
        System.out.print(root.data + " -> ");
        if(root.left != null) System.out.print(root.left.data + " ");
        if(root.right != null) System.out.print(root.right.data + " ");
        System.out.println();
        display(root.left);
        display(root.right);
    }
    public static void main(String[] args) {
        Node root = new Node(17);
        Node a = new Node(19);
        Node b = new Node(9);
        root.left = a;
        root.right = b;
        Node s = new Node(16);
        Node r = new Node(6);
        Node z = new Node(100);
        a.left = s;
        a.right = r;
        b.right = z;
        display(root);
    }
}
