package Heaps;

import java.util.*;

public class KthSmallestElement {

    public static int mxHeap(int[] uarr, int k){
        PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());
        for(int ele : uarr){
            pq.add(ele);
            if(pq.size() > k){
                pq.remove();
            }
        }
        return pq.peek();
    }
    public static void main(String[] args) {
        int[] uarr = {7, 10, 4, 3, 20, 15};
        int k = 3;

        System.out.println(mxHeap(uarr, k));

    }
}
