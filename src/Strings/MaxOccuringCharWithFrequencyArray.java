package Strings;

public class MaxOccuringCharWithFrequencyArray {

    public static char maxOccuring(String s){

        int n = s.length();
        int[] freq = new int[26];
        for(int i = 0; i < n; i++){
            char ch = s.charAt(i);
            int idx = ch - 97;
            freq[idx]++;
        }
        int maxFreq = 0;
        char ans = s.charAt(0);
        for(int i = 0; i < 26; i++){
            if(freq[i] > maxFreq){
                maxFreq = freq[i];
                ans = (char)(i + 97);
            }
        }
        return ans;
    }
    public static void main(String[] args) {
        String s = "narayan";
        System.out.println(maxOccuring(s));
    }
}
