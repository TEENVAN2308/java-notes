package BASICS.WrapperClass;

import java.util.Set;
import java.util.HashSet;
/**
 * Wrapper_revision
 * concepts : 
 * autoboxing
 * unboxing
 * why we create wrapper class
 * using wrapper class in set because they accept generic datatype.
 */
public class Wrapper_revision {
public static void main(String[] args) {
    int b =42;
    Integer a= b; //autoboxing  [ conversion of integer value to its respective wrapper class ]
    
    int c= Integer.valueOf(a);//unboxing [ conversion of Wrapper class to its primitive datatype ]
    System.out.println(" value of a "+a+" : it's hashcode value : "+a.hashCode()); // we can use methods like hashcode as the a is the Wrapper object reference variable. 
    System.out.println("value of c "+c);

// where can we use Wrapper Class 
//1 . as a generic datatype
    
    Set<Integer> list = new HashSet<>();

//2. to set the value as null which is not possible in primitive int datatype.

    a = null;
    System.out.println("setting the value of 'a' as null : "+a);
    
//3. To finalise the value 
    //Integer ac = 10;
    //ac.intValue() = 20; // try uncommenting the line and see the  Compilation Error 


    
}
    
}