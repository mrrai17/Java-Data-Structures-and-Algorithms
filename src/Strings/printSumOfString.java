package Strings;

public class printSumOfString {

    public static int sumOfSubString(String s){
        int sum = 0;
        int n = s.length();
        for(int i = 0; i < n; i++){
            for(int j = i + 1; j <= n; j++){
                String sub = s.substring(i, j);
                sum += Integer.parseInt(sub);
            }
        }
        return sum;
    }
    public static void main(String[] args) {
        String s = "1709";
        System.out.println(sumOfSubString(s));
    }
}
