package Heaps;

import java.util.*;

public class minimumCostToConnectRopes {

    public static int minHeap(int[] uarr){
        PriorityQueue<Integer> pq = new PriorityQueue<>();

        for(int ele : uarr){
            pq.add(ele);
        }
        int totalCost = 0;
        while(pq.size() > 1){
            int ft = pq.remove();
            int sc = pq.remove();
            int cost = ft + sc;
            totalCost += cost;

            pq.add(cost);
        }
        return totalCost;
    }
    public static void main(String[] args) {
        int[] uarr = {4, 2, 7, 6, 9};
        System.out.println(minHeap(uarr));

    }
}
