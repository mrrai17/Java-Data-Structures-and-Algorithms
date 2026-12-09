package DoublyLinkedList;

public class FlattenDoublyLinkedList {

    public static class Node {
        int val;
        Node next;
        Node prev;
        Node child;

        public Node(int val) {
            this.val = val;
        }
    }

    public static Node flatten(Node head) {

        Node temp = head;

        while (temp != null) {

            Node t = temp.next;

            if (temp.child != null) {

                Node c = flatten(temp.child);

                temp.next = c;
                c.prev = temp;

                while (c.next != null) {
                    c = c.next;
                }

                c.next = t;

                if (t != null) {
                    t.prev = c;
                }
            }

            temp.child = null;
            temp = t;
        }

        return head;
    }

    public static void display(Node head) {

        Node temp = head;

        while (temp != null) {
            System.out.print(temp.val + " ");
            temp = temp.next;
        }

        System.out.println();
    }

    public static void main(String[] args) {

        // Main list
        Node a = new Node(1);
        Node b = new Node(2);
        Node c = new Node(3);
        Node d = new Node(4);

        a.next = b;
        b.prev = a;

        b.next = c;
        c.prev = b;

        c.next = d;
        d.prev = c;

        // Child list of 2
        Node x = new Node(5);
        Node y = new Node(6);

        x.next = y;
        y.prev = x;

        // Child list of 3
        Node p = new Node(7);
        Node q = new Node(8);

        p.next = q;
        q.prev = p;

        b.child = x;
        c.child = p;

        Node head = flatten(a);

        display(head);
    }
}