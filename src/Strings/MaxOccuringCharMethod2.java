package Strings;// Sliding window Apporoach :-

import java.util.*;
public class MaxOccuringCharMethod2 {

    public static char maxOccuring(String s) {

        int n = s.length();
        int maxFreq = 1;
        char ans = s.charAt(0);
        char[] u = s.toCharArray();
        Arrays.sort(u);

        int i = 0, j = 0;
        while (j < n) {
            if (u[i] == u[j]) j++;
            else {
                int freq = j - i;
                if (freq > maxFreq) {
                    maxFreq = freq;
                    ans = u[i];
                }
                i = j;

            }
        }
        int freq = j - i;
        if (freq > maxFreq) {
            maxFreq = freq;
            ans = u[i];
        }
        return ans;

    }
    public static void main(String[] args) {
        String s = "janakpuriii";
        System.out.println(maxOccuring(s));
    }
}
