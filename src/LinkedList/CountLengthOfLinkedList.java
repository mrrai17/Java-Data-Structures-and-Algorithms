package LinkedList;

public class CountLengthOfLinkedList {

    public static class Node{
        int data;
        Node next;

        public Node(int data){
            this.data = data;
        }
    }

    public static int countLength(Node head){

        int ct = 0;
        while(head != null){
            ct++;
            head = head.next;
        }
        return ct;
    }

    public static void main(String[] args) {

        Node u = new Node(9);
        Node x = new Node(12);
        Node y = new Node(3);
        Node z = new Node(12);

        u.next = x;
        x.next = y;
        y.next = z;

        System.out.println(countLength(u));
    }

}
