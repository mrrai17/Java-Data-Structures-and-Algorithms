package DoublyLinkedList;

public class BasicsDoublyll {

    public static class Node {
        int val;
        Node next;
        Node prev;

        Node(int val){
            this.val = val;
        }
    }

    public static void display(Node head){
        Node temp = head;
        while(temp != null){
            System.out.print(temp.val + " ");
            temp = temp.next;
        }
        System.out.println();
    }

    public static void displayRev(Node tail){
        Node temp = tail;
        while(temp != null){
            System.out.print(temp.val + " ");
            temp = temp.prev;
        }
        System.out.println();
    }

    public static void displayAll(Node random){
        Node temp = random;
        while(temp.prev != null){
            temp = temp.prev;
        }
        while(temp != null){
            System.out.print(temp.val + " ");
            temp = temp.next;
        }
        System.out.println();
    }

    public static Node insertAtHead(Node head, int x){
        Node t = new Node(x);
        t.next = head;
        head.prev = t;
        head = t;
        return head;
    }

    public static void insertAtTail(Node head, int y){
        Node temp = head;
        while(temp.next != null){
            temp = temp.next;
        }
        Node k = new Node(y);
        temp.next = k;
        k.prev = temp;
    }

    public static void insertAtIdx(Node head, int idx, int x){
        Node s = head;
        for(int i = 1; i <= idx - 1; i++){
            s = s.next;
        }
        Node r = s.next;
        Node t = new Node(x);
        s.next = t;
        t.prev = s;
        t.next = r;
        r.prev = t;


    }

    public static void main(String[] args) {
        Node u = new Node(9);
        Node a = new Node(5);
        Node b = new Node(6);
        Node c = new Node(8);
        Node e = new Node(12);

        u.prev = null;
        u.next = a;
        a.prev = u;
        a.next = b;
        b.prev = a;
        b.next = c;
        c.prev = b;
        c.next = e;
        e.prev = c;
        e.next = null;

        display(u);
//        displayRev(e);
//        displayAll(e);
//        Node newHead = insertAtHead(u, 100);
//        display(newHead);

//        insertAtTail(e,1000);
//        display(u);
        insertAtIdx(u, 2, 1719);
        display(u);
    }
}
