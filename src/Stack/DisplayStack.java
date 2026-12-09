package Stack;

import java.util.Stack;

public class DisplayStack {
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
        while(tst.size()>0){
            int x = tst.pop();
            System.out.print(x + " ");
            st.push(x);
        }
        System.out.println();
        System.out.println(st);

//        int n = st.size();
//        int[] uarr = new int[n];
//
//        for(int i = n - 1; i >= 0; i--){
//            uarr[i] = st.pop();
//        }
//        for(int i = 0; i < n; i++){
//            System.out.print(uarr[i] + " ");
//            st.push(uarr[i]);
//        }
    }
}
