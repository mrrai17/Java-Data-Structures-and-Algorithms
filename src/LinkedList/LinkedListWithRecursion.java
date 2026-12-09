package LinkedList;

public class LinkedListWithRecursion {

    public static class Node{
        int data;
        Node next;

        public Node(int data){
            this.data = data;
        }
    }
    public static void displayll(Node head){

        if(head == null) return;
        System.out.print(head.data + " ");
        displayll(head.next);
    }

    public static void displayllReverse(Node head){

        if(head == null) return;
        displayllReverse(head.next);
        System.out.print(head.data + " ");
    }
    public static void main(String[] args) {

        Node u = new Node(17);
        Node x = new Node(2);
        Node y = new Node(10);
        Node z = new Node(16);

        u.next = x;
        x.next = y;
        y.next = z;

        displayll(u);
        System.out.println();
        displayllReverse(u);

    }
}
