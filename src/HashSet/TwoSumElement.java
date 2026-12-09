package HashSet;

import java.util.HashSet;

public class TwoSumElement {

    public static boolean TwoSum(int[] arr, int tg){
        HashSet<Integer> set = new HashSet<>();
        for(int ele : arr){
            int rem = tg - ele;
            if(set.contains(rem)) return true;
            set.add(ele);
        }
        return false;
    }
    public static void main(String[] args) {
        int[] arr = {2, 4, 5, -1, -2, 7, 9, 3, 6, 17, 19, 8};
        int tg = 17;

        System.out.println(TwoSum(arr, tg));

    }
}
