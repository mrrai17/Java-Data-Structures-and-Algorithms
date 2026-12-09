package DynamicProgramming;

import java.util.*;

public class CostClimbingStairs {
    static int[] dp;
    public static int minCostStairs(int[] cost){
        int n = cost.length;
        dp = new int[n];
        Arrays.fill(dp, -1);
        return Math.min(minCost(0, cost), minCost(1, cost));
    }

    public static int minCost(int i, int[] cost){
        if(i >= cost.length) return 0;
        if(dp[i] != -1) return dp[i];
        return dp[i] = cost[i] + Math.min(minCost(i + 1, cost), minCost(i + 2, cost));
    }
    public static void main(String[] args) {
        int[] cost = {10, 15, 20};
        System.out.println(minCostStairs(cost));
    }
}
