package DynamicProgramming;

public class FibonacciQuestion {
    static int[] dp;
    public static int fibo(int num){
        if(num <= 1) return num;
        if(dp[num] != 0) return dp[num];
        int ans = fibo(num - 1) + fibo(num - 2);
        dp[num] = ans;
        return ans;
    }
    public static int nthFibo(int num){
        dp = new int[num + 1];
        return fibo(num);
    }
    public static void main(String[] args) {

        System.out.println(nthFibo(7));
    }
}
