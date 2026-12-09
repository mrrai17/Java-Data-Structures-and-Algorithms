package HashMap;

import java.util.*;

public class MaxFrequency {
    public static void main(String[] args) {
        int[] arr = {2, 3, 2, 4, 5, 6, 7, 5, 4, 5, 4, 5, 3, 5};
        Map<Integer, Integer> freq = new HashMap<>();

        for(int e : arr){
            if(!freq.containsKey(e)){
                freq.put(e, 1);
            }
            else{
                freq.put(e, freq.get(e) + 1);
            }
        }
        System.out.println("Frequency Map");
        System.out.println(freq.entrySet());

        int maxFreq = 0, ansKey = -1;
//        for(var e : freq.keySet()){
//            if(freq.get(e) > maxFreq){
//                maxFreq = freq.get(e);
//                ansKey = e;
//            }
//        }
//        System.out.printf("%d has max frequency & It occures %d times ", ansKey, maxFreq);
        for(var el : freq.entrySet()){
            if(el.getValue() > maxFreq){
                maxFreq = el.getValue();
                ansKey = el.getKey();
            }
        }
        System.out.printf("%d has max frequency & It occures %d times ", ansKey, maxFreq);
    }

}
