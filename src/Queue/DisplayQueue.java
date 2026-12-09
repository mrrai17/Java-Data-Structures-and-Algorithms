package Queue;

import java.util.*;

public class DisplayQueue {
    public static void main(String[] args) {
        Queue<Integer> q = new LinkedList<>();
        q.add(1);
        q.add(2);
        q.add(3);
        q.add(4);
        q.add(5);
        System.out.println(q);

        Queue<Integer> Tqueue = new ArrayDeque<>();
        while(q.size() > 0){
            System.out.print(q.peek() + " ");
            Tqueue.add(q.poll());
        }
        while(Tqueue.size()>0){
            q.add(Tqueue.poll());
        }
        System.out.println();

        System.out.println(q);

    }
}
