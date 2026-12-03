package BASICS;
import java.lang.reflect.Array;
import java.util.*;
class array{

public static void main(String[] args) {
    int[] ar= new int[]{1,2,3,4,5};
    System.out.println(ar.length);
    System.out.println(ar[0]); //O(1)
   try{
    System.out.println(ar[6]=10);
   }
   catch(Exception e)
   {
System.out.println(e);
   }
    for(int n:ar)
    {
        System.out.println(n);//O(n)
        if(n==5)  System.out.println("Total search time : O(n) where n =5");
    }
    //default value
    String str[]= new String[5];
    boolean str2[]= new boolean[5];
    int i =0;
    for(String y :str)
    {
        System.out.print(y+" : ");
        if(i<5)
        System.out.println(str2[i++]);
    }

    int[] copy = new int[ar.length];
    System.arraycopy(ar, 0,copy, 3, 0);
    for(int ii :copy)
        {
            System.out.println(ii);
        } 

}

}