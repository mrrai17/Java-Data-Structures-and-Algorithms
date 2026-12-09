package LinkedList;

public class ImplementationLinkedList{

    public static class Node{
        int data;
        Node next;

        Node(int data){
            this.data = data;
        }
    }

    public static class LinkedList{
        Node head = null;
        Node tail = null;

        void insertAtTail(int val){
            Node temp = new Node(val);
            if(head == null){
                head = temp;
            }
            else{
                tail.next = temp;
            }
            tail = temp;
        }

        void insertAtHead(int val){
            Node temp = new Node(val);
            if(head == null){
                head = tail = temp;
            }
            else{
                temp.next = head;
                head = temp;
            }
        }

        void insertAt(int idx, int val){
            Node t = new Node(val);
            Node temp = head;

            if(idx == size()){
                insertAtTail(val);
                return;
            }

            else if(idx == 0){
                insertAtHead(val);
                return;
            }

            else if(idx < 0 || idx > size()){
                System.out.println("Wrong Index");
                return;
            }

            for(int i = 1; i <= idx - 1; i++){
                temp = temp.next;
            }
            t.next = temp.next;
            temp.next = t;
        }

        int getAt(int idx){
            if(idx < 0 || idx >= size()){
                System.out.println("Wrong Index");
                return -1;
            }
            Node temp = head;
            for(int i = 1; i <= idx; i++){
                temp = temp.next;
            }
            return temp.data;

        }
        void deleteAt(int idx){

            if(idx < 0 || idx >= size()){
                System.out.println("Wrong Index");
                return;
            }

            if(idx == 0){
                head = head.next;
                if(head == null){
                    tail = null;
                }
                return;
            }
            Node temp = head;
            for(int i = 1; i <= idx - 1; i++){
                temp = temp.next;
            }

            if(temp.next == tail){
                tail = temp;
            }

            temp.next = temp.next.next;


        }

        void display(){
            Node temp = head;
            while(temp != null){
                System.out.print(temp.data + " ");
                temp = temp.next;
            }
            System.out.println();
        }

        int size(){
            Node temp = head;
            int count = 0;
            while(temp != null){
                count++;
                temp = temp.next;
            }
            return count;
        }
    }

    public static void main(String[] args) {
        LinkedList ll = new LinkedList();
        ll.insertAtTail(17);
        ll.insertAtTail(19);
        ll.insertAtTail(25);
        ll.insertAtTail(22);

        ll.insertAt(5,31);
        ll.display();
        ll.deleteAt(0);
        ll.display();
        System.out.println(ll.head.data);

    }
}