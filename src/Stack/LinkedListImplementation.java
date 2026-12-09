package Stack;

public class LinkedListImplementation {

    public static class Node{ // User Defined Data! Type
        int val;
        Node next;
        Node(int val){
            this.val = val;
        }
    }
    public static class LLStack{ // User Defined Data Structure!

        private Node head = null;
        private int size = 0;

        void push(int x){
            Node temp = new Node(x);
            temp.next = head;
            head = temp;
            size++;
        }

        void displayRecursion(Node h){
            if(h == null) return;
            displayRecursion(h.next);
            System.out.print(h.val + " ");
        }

        void display(){
            displayRecursion(head);
            System.out.println();
        }

        void displayReverse(){
            Node temp = head;
            while(temp != null){
                System.out.print(temp.val + " ");
                temp = temp.next;
            }
            System.out.println();
        }

        int size(){
            return size;
        }

        int pop(){
            if(head == null){
                System.out.println("Stack is Empty!");
                return -1;
            }
            int x = head.val;
            head = head.next;
            size--;
            return x;
        }

        int peek(){
            if(head == null){
                System.out.println("Stack is Empty!");
                return -1;
            }
            return head.val;
        }

        boolean isEmpty(){
            if(size == 0){
                return true;
            }
            return false;
        }


    }
    public static void main(String[] args) {
        LLStack st = new LLStack();
        st.push(1);
        st.push(2);
        st.push(3);
        st.push(4);
        st.push(5);
        st.display();
        System.out.println(st.size());
        st.pop();
        st.pop();
        st.display();
        System.out.println(st.peek());

    }
}
