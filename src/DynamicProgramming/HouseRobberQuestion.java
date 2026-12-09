package DynamicProgramming;

import java.util.*;

public class HouseRobberQuestion {

    static int[] dp;
    public static int findmx(int[] arr){
        int n = arr.length;
        dp = new int[n];
        Arrays.fill(dp, -1);
        return loot(0, arr);
    }
    public static int loot(int i, int[] arr){
        if(i >= arr.length) return 0;
        if(dp[i] != -1) return dp[i];
        int pick = arr[i] + loot(i + 2, arr);
        int skip = loot(i + 1, arr);
        return dp[i] = Math.max(pick, skip);

//        int ans = Math.max(pick, skip);
//        dp[i] = ans;
//        return ans;
    }
    public static void main(String[] args) {

        int[] arr = {2, 7, 9, 3, 1};
        System.out.println(findmx(arr));
    }
}
