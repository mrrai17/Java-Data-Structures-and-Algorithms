package Queue;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.LinkedList;

public class DequeDSA {
    public static void main(String[] args) {
        Deque<Integer> dq = new ArrayDeque<>();
        Deque<Integer> dqll = new LinkedList<>();

        dq.addLast(1);
        dq.addLast(2);
        dq.addLast(3);
        dq.addLast(4);
        dq.addLast(5);
        dq.addLast(6);
        System.out.println(dq);
        dq.remove();
        System.out.println(dq);
    }
}
