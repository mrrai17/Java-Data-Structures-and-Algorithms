package HashMap;

import java.util.*;

public class LargestSubArray {

    public static int zeroSumSubArray(int[] uarr, int n){
        HashMap<Integer, Integer> mp = new HashMap<>();
        int mxLen = 0, prefSum = 0;
        mp.put(0, -1);
        for(int i = 0; i < uarr.length; i++){
            prefSum += uarr[i];
            if(mp.containsKey(prefSum)){
                mxLen = Math.max(mxLen, i - mp.get(prefSum));
            }
            else{
                mp.put(prefSum, i);
            }
        }
        return mxLen;

    }
    public static void main(String[] args) {
        int[] uarr = {15, -2, 2, -8, 1, 7, 10};
        System.out.println(zeroSumSubArray(uarr, uarr.length));
    }
}
