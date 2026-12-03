package BASICS.Sets;
import java.util.Collection;
import java.util.HashSet;
import java.util.Set;

public class HashSetIntro {
    public static void main(String[] args) {
        Set<String> fruits = new HashSet<>();
        //add
        fruits.add("Apple");
        System.out.println(fruits.contains("Apple"));
        //size
        fruits.size();
        //remove
        fruits.remove("Apple");
        System.out.println(fruits.contains("Apple"));
        fruits.add("Orange");
        fruits.add("Orange21");
        fruits.add("Orange22");
        fruits.add("Orange23");
        //iterate
        for(String fruit :fruits)
        {
            System.out.println(fruit);
        }
        //checking hashcode and order -- even though it doesn't guarantee the order
        for(String fruit :fruits)
        {
            System.out.println(fruit.hashCode());
        }

    }
}
