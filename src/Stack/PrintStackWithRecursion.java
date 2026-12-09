package Stack;

import java.util.Stack;

public class PrintStackWithRecursion {

    public static void displayRecursion(Stack<Integer> st){
        if(st.size() == 0) return;
        int top = st.pop();
        displayRecursion(st);
        System.out.print(top + " ");
        st.push(top);
    }

    public static void displayRecursionRev(Stack<Integer> st){

        if(st.size() == 0) return;
        int top = st.pop();
        System.out.print(top + " ");
        displayRecursionRev(st);
        st.push(top);
    }
    public static void main(String[] args) {
        Stack<Integer> st = new Stack<>();
        st.push(1);
        st.push(2);
        st.push(3);
        st.push(4);
        st.push(5);

        displayRecursion(st);
        System.out.println();
        displayRecursionRev(st);
    }
}
