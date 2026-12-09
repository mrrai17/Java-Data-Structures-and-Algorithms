package Trees;

public class TreeSize {
//    static int size = 0;
    public static class Node{
        int data;
        Node left;
        Node right;

        public Node(int data){
            this.data = data;
        }
    }
    public static void preOrder(Node root){
        if(root == null) return;
        System.out.print(root.data + " ");
//        size++;
        preOrder(root.left);
        preOrder(root.right);
    }

    public static int sizeOfTree(Node root){
        if(root == null) return 0;
        return 1 + sizeOfTree(root.left) + sizeOfTree(root.right);
    }

    public static int sumOfNodes(Node root){
        if(root == null) return 0;
        return root.data + sumOfNodes(root.left) + sumOfNodes(root.right);
    }

    public static int heightOfTree(Node root){
        if(root == null || ((root.left == null && root.right == null))) return 0;
        return 1 + Math.max(heightOfTree(root.left), heightOfTree(root.right));
    }

    public static int mxOfTree(Node root){
        if(root == null) return Integer.MIN_VALUE;
        int a = root.data;
        int b = mxOfTree(root.left);
        int c = mxOfTree(root.right);
        return Math.max(a, Math.max(b, c));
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
//        preOrder(root);
        System.out.println(sizeOfTree(root));
        System.out.println(sumOfNodes(root));
        System.out.println(mxOfTree(root));
        System.out.println(heightOfTree(root));

    }
}
