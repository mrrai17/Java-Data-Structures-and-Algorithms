package LinkedList;

public class Basics {

    public static class Node{
        int data;
        Node next;
        public Node(int data){
            this.data = data;
        }
    }

    public static void displayLinkedList(Node head){

        Node temp = head;
        while(temp != null){
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
        System.out.println();
    }
    public static void main(String[] args) {
        Node e = new Node(12);
        Node a = new Node(5);
        Node b = new Node(9);
        Node c = new Node(6);
        Node d = new Node(8);

        e.next = a;
        a.next = b;
        b.next = c;
        c.next = d;

        Node temp = e;
        while(temp != null){
            System.out.print(temp.data + " ");
            temp = temp.next;

        }
//        displayLinkedList(e);
    }
}
