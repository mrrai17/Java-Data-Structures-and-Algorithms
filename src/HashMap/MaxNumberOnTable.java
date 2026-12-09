package HashMap;

import java.util.*;

public class MaxNumberOnTable {
    static int mxNumOnTable(int[] bag){
        HashSet<Integer> table = new HashSet<>();
        int mx = 0;
        for(int i = 0; i < bag.length; i++){
            int num = bag[i];
            if(table.contains(num)){
                table.remove(num);
            }
            else{
                table.add(num);
                mx = Math.max(mx, table.size());
            }
        }
        return mx;
    }
    public static void main(String[] args) {

        int[] nums = {2, 1, 1, 3, 2, 4, 3, 4};
        System.out.println(mxNumOnTable(nums));

    }
}
