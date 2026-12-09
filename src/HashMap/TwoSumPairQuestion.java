package HashMap;

import java.util.*;

public class TwoSumPairQuestion {

    public static int[] twoSum(int[] nums, int tg){
        int n = nums.length;
        int[] ans = {-1};
        for(int i = 0; i < n; i++){
            for(int j = i + 1; j < n; j++){
                if(nums[j] == tg - nums[i]){
                    ans = new int[]{i, j};
                    return ans;
                }
            }
        }
        return ans;
    }

    public static int[] twoSumDiff(int[] nums, int target){
        int n = nums.length;
        int[] ans = {-1};
        HashMap<Integer, Integer> mp = new HashMap<>();
        for(int i = 0; i < n; i++){
            int partner = target - nums[i];
            if(mp.containsKey(partner)){
                ans = new int[]{mp.get(partner), i};
                return ans;
            }
            mp.put(nums[i], i);
        }
        return ans;
    }
    public static void main(String[] args) {

        int[] nums = {17, 19, 9, 3, 6, 5};
        int tg = 20;

        System.out.println(Arrays.toString(twoSum(nums, tg)));
        System.out.println(Arrays.toString(twoSumDiff(nums, tg)));

    }
}
