package Stack;

import java.util.Stack;

public class InsertionInStack {
    public static void main(String[] args) {
        Stack<Integer> st = new Stack<>();
        st.push(1);
        st.push(2);
        st.push(3);
        st.push(4);
        st.push(5);
        System.out.println(st);

        int idx = 3;
        int x = 17;
        Stack<Integer> tst = new Stack<>();
        while(st.size()>idx){
            tst.push(st.pop());
        }
        st.push(x);
        while(tst.size()>0){
            st.push(tst.pop());
        }
        System.out.println(st);


    }
}
