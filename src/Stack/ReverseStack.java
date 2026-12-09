package Stack;

import java.util.Stack;

public class ReverseStack {
    public static void main(String[] args) {
        Stack<Integer> st = new Stack<>();
        st.push(1);
        st.push(2);
        st.push(3);
        st.push(4);
        st.push(5);
        System.out.println(st);

        Stack<Integer> tst = new Stack<>();
        while(st.size()>0){
            tst.push(st.pop());
        }
        System.out.println(tst);
        Stack<Integer> nst = new Stack<>();
        while(tst.size()>0){
            nst.push(tst.pop());
        }
        System.out.println(nst);
        Stack<Integer> mst = new Stack<>();
        while(nst.size()>0){
            mst.push(nst.pop());
        }
        System.out.println(mst);
    }
}
