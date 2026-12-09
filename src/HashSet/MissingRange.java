package HashSet;

import java.util.ArrayList;
import java.util.HashSet;

public class MissingRange {

    public static ArrayList<Integer> range(ArrayList<Integer> arr, int low, int high){
        ArrayList<Integer> ans = new ArrayList<>();
        HashSet<Integer> set = new HashSet<>();
        for(int ele : arr){
            set.add(ele);
        }
        for(int i = low; i <= high; i++){
            if(!set.contains(i)) ans.add(i);
        }
        return ans;
    }
    public static void main(String[] args) {
        ArrayList<Integer> arr = new ArrayList<>();
        arr.add(2);
        arr.add(4);
        arr.add(7);
        arr.add(9);

        int low = 1;
        int high = 10;

        System.out.println(range(arr, low, high));

    }
}
