package Queue;

import java.util.*;

public class ImplementQueueUsingStackPopEfficient {
    static Stack<Integer> st1 = new Stack<>();
    static Stack<Integer> st2 = new Stack<>();

    public static void push(int x){
        if(st1.size() == 0) st1.push(x);
        else{
            while(st1.size() > 0){
                st2.push(st1.pop());
            }
            st1.push(x);
            while(st2.size()>0){
                st1.push(st2.pop());
            }
        }

    }

    public static int pop(){
        return st1.pop();
    }

    public static int peek(){
        return st1.peek();
    }
    public static void main(String[] args) {
        // ImplementQueueUsingStackPopEfficient q = new ImplementQueueUsingStackPopEfficient();

        push(1);
        push(2);
        push(3);
        push(4);
        push(5);

        System.out.println(st1);

        System.out.println("Peek: " + peek());

        System.out.println("Pop: " + pop());

        System.out.println(st1);

    }
}
