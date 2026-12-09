package HashMap;

import java.util.HashSet;

public class LongestConsecutive {
    public static int longestStreak(int[] nums){
        HashSet<Integer> st = new HashSet<>();
        int mxStreak = 0;
        for(int num : nums){
            st.add(num);
        }
        for(int num : st){
            if(!st.contains(num - 1)){
                int currNum = num;
                int currStreak = 1;
                while(st.contains(currNum + 1)){
                    currStreak++;
                    currNum++;
                }
                mxStreak = Math.max(mxStreak, currStreak);
            }
        }
        return mxStreak;
    }
    public static void main(String[] args) {
        int[] nums = {100, 2, 3, 4, 5, 6, 9, 10, 100, 200};
        System.out.println(longestStreak(nums));

    }
}
