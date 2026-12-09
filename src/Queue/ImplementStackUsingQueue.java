package Queue;

import java.sql.SQLOutput;
import java.util.*;

public class ImplementStackUsingQueue {

    static Queue<Integer> q = new LinkedList<>();

    public static void push(int val){
        q.add(val);
    }

    public static int peek(){
        for(int i = 1; i <= q.size() - 1; i++){
            q.add(q.remove());
        }
        int val = q.peek();
        q.add(q.remove());
        return val;
    }

    public static int pop(){
        for(int i = 1; i <= q.size() - 1; i++){
            q.add(q.remove());
        }
        int val = q.remove();
        return val;
    }
    public static void main(String[] args) {
        push(1);
        push(2);
        push(3);
        push(4);
        push(5);

        System.out.println(q);

        System.out.println("Peek: " + peek());

        System.out.println("Pop: " + pop());

        System.out.println(q);
    }
}
