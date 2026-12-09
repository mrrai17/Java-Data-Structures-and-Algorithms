package HashSet;

import java.util.*;


public class FindDistinctElement {

    public static int distinct(int[] arr) {
        HashSet<Integer> set = new HashSet<>();
        for (int ele : arr) {
            set.add(ele);
        }
        return set.size();

    }
    public static void main(String[] args) {
        int[] arr = {2, 2, 3, 2};
        System.out.println(distinct(arr));

    }
}
