package Heaps;

import java.util.*;

public class nearlySorted {

    public static void minHeap(int[] uarr, int k){
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        int idx = 0;
        for(int ele : uarr){
            pq.add(ele);
            if(pq.size() > k){
                uarr[idx++] = pq.remove();
            }
        }
        while(pq.size() > 0){
            uarr[idx++] = pq.remove();
        }
    }
    public static void main(String[] args) {
        int[] uarr = {6, 5, 3, 2, 8, 10, 9};
        int k = 3;
        minHeap(uarr, k);
        System.out.println(Arrays.toString(uarr));

    }
}
