package Stack;

import java.util.Stack;

public class PrefixToInfixExpression {
    public static void main(String[] args) {
        String str = "-9/*+5346";
        System.out.println(str);
        int n = str.length();
        Stack<String> val = new Stack<>();
        for(int i = n - 1; i >= 0; i--){
            char ch = str.charAt(i);
            int ascii = (int)ch;
            if(ch >= 48 && ch <= 57){
                String s = "" + ch;
                val.push(s);
            }else{
                String v1 = val.pop();
                String v2 = val.pop();
                char op = ch;
                String t = "(" + v1 + op + v2 + ")";
                val.push(t);
            }
        }
        System.out.println(val.peek());
    }
}
