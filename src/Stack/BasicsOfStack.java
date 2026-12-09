package Stack;
import java.util.Stack;

public class BasicsOfStack {
    public static void main(String[] args) {
        Stack<Integer> st = new Stack<>();
        st.push(8);
        st.push(6);
        st.push(5);
        st.push(9);
        st.push(12);


        Stack<Integer> tst = new Stack<>();
        while(st.size()>0){
            tst.push(st.pop());
        }

        Stack<Integer> nst = new Stack<>();
        while(tst.size()>0){
            nst.push(tst.pop());
        }
        System.out.println(nst);
    }
}
