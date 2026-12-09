package Queue;

import java.util.*;

public class ReverseFirstkElement {

    public static void reverseFirstK(Queue<Integer> q, int k) {

        Stack<Integer> st = new Stack<>();

        // Put first k elements into stack
        for(int i = 0; i < k; i++) {
            st.push(q.remove());
        }

        // Put them back into queue
        while(st.size() > 0) {
            q.add(st.pop());
        }

        // Move remaining elements to the back
        int remaining = q.size() - k;

        for(int i = 0; i < remaining; i++) {
            q.add(q.remove());
        }
    }

    public static void main(String[] args) {

        Queue<Integer> q = new LinkedList<>();

        q.add(3);
        q.add(2);
        q.add(1);
        q.add(4);
        q.add(5);

        int k = 3;

        System.out.println("Before: " + q);

        reverseFirstK(q, k);

        System.out.println("After: " + q);
    }
}

