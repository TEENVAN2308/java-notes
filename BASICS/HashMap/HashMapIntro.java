package BASICS.HashMap;

import java.util.HashMap;
import java.util.Map;

/**
 * Introduction to HashMap
 */
public class HashMapIntro {

    public static void main(String[] args) {
        //1. creation of map
        Map<String, Integer> fruits = new HashMap<>();
        //2. putting into map
        fruits.put("Apple",10);
        fruits.put("Banana",30);
        //3. get the value
        int a = fruits.get("Apple");
        System.out.println("the total number of Apple is "+a);
        //4. updating the value
        fruits.put("Apple",20);
        a= fruits.get("Apple");
        System.out.println("the total number of Apple now "+a);
        //5. using keySet --> a set of UNIQUE Key present in the HashMap
        for(String list : fruits.keySet())
        {
            System.out.println(list);
        }
        //checking the size of the HashMap
        System.out.println(fruits.size());
        //Two function to find the key and value --> containsKey and containsValue
        boolean doesContainKey = fruits.containsKey("Apple");
        boolean doesContainValue = fruits.containsValue(10);
        System.out.println("does it contain Banana ? : "+doesContainKey+" \ndoes it contain 15 for any fruits ? : "+doesContainValue);
        //removal of values
        //removal of particular key and its respective value
        fruits.remove("Apple",20);
        System.out.println("removal of the value Apple in the Fruits Hashmap : "+fruits);
        for(String list : fruits.keySet())
        {
            System.out.println(list);
        }
        //removal of all values
        fruits.clear();
        System.out.println(fruits);




    }
}