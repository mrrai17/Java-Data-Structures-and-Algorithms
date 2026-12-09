package HashMap;

import java.util.*;

public class BasicsOfHashMap {

    static void HashMapMethods(){
        Map<String, Integer> mp = new HashMap<>();
        mp.put("Temporary", 100);
        mp.put("TemporaryNext", 200);
        mp.put("Permanant", 300);
        mp.put("PermanantNext", 400);
        mp.put("Random", 500);
        System.out.println(mp.entrySet());
        System.out.println(mp.keySet());
        System.out.println(mp.values());
        System.out.println(mp.get("Temporary"));

        for(String key : mp.keySet()){
            System.out.printf("Age of %s is %d\n", key, mp.get(key));
        }
        System.out.println();

        for(Map.Entry<String, Integer> e : mp.entrySet()){
            System.out.printf("Age of %s is %d\n", e.getKey(), e.getValue());
        }
        System.out.println();

        for(var ans : mp.entrySet()){
            System.out.printf("Age of %s is %d\n", ans.getKey(), ans.getValue());
        }
    }
    public static void main(String[] args) {
        HashMapMethods();

    }
}
