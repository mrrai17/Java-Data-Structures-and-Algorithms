package Queue;

import java.util.*;

public class ImplementStackUsingQueuePopEfficient {
    static Queue<Integer> q = new LinkedList<>();

    public static void push(int x){
        if(q.size() == 0) q.add(x);
        else{
            q.add(x);
            for(int i = 1; i <= q.size() - 1; i++){
                q.add(q.remove());
            }
        }
    }

    public static int peek(){
        return q.peek();
    }

    public static int pop(){
        return q.remove();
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
