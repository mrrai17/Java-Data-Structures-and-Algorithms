package Queue;

import java.util.*;

public class ImplementQueueUsingStack {

    Stack<Integer> st1 = new Stack<>();
    Stack<Integer> st2 = new Stack<>();

    public void push(int x){
        st1.push(x);
    }

    public int pop() {
        while(st1.size() > 1){
            st2.push(st1.pop());
        }
        int val = st1.pop();
        while(st2.size() > 0){
            st1.push(st2.pop());
        }
        return val;
    }

    public int peek(){
        while(st1.size() > 1){
            st2.push(st1.pop());
        }
        int ans = st1.peek();
        while(st2.size() > 0){
            st1.push(st2.pop());
        }
        return ans;
    }
    public static void main(String[] args) {
        ImplementQueueUsingStack q = new ImplementQueueUsingStack();

        q.push(1);
        q.push(2);
        q.push(3);
        q.push(4);
        q.push(5);

        System.out.println(q.st1);

        System.out.println("Peek: " + q.peek());

        System.out.println("Pop: " + q.pop());

        System.out.println(q.st1);

    }
}
