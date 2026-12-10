package BASICS.HashMap;

import java.util.HashMap;
import java.util.Map;

/**
 * getOrDefault(), putIfAbsent() and entrySet()
 * HashMapDSAImportantMethods
 */
public class HashMapDSAImportantMethods {
    public static void main(String[] args) {
        
        Map<String,Integer> list = new HashMap<>();
        list.put("apple", 100);
        list.put("banana", 1100);
        list.put("orange", 130);
        list.put("kiwi",400);
        //getOrDefault --> if key found ,return its value otherwise return the value i am providing you
        System.out.println(list.getOrDefault("kiwi",300));
        //when we don't have the key
        System.out.println(list.getOrDefault("kiwikibiwi",300));

        //REAL WORLD EXAMPLE 
        //basically this example is showing 
        int[] arr = {1, 2, 2, 3, 1, 1};

        HashMap<Integer, Integer> map = new HashMap<>();

        for(int num : arr) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }

        System.out.println(map);
        
        //putIfAbsent -- agr nhi hai tw daal do
        map.putIfAbsent(56,31 );
        System.out.println("put  if absent 56"+map);

        // revision
        System.out.println(frequency());
    }
 
    public static Map<Integer ,Integer> frequency()
    {
        int ar[]={1,2,3,4,5,8,1,1,3,4,5};
        Map<Integer, Integer > count = new HashMap<>();
        for(int num:ar)
        {
            count.put(num, count.getOrDefault(num,0)+1);
        }
        return count;
    }
}
