package BASICS.ENUMS;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        
        try{
System.out.println("day daal lwde");
        Scanner in =new Scanner(System.in);
        String s = in.nextLine().toUpperCase();
        days day = days.valueOf(s);

        switch (day) {
           case SUNDAY :
            System.out.println("SUNDAY HAI JI");
            break;
            default : 
            System.out.println("CHl lwde");
            break;
            
        }
        in.close();
        }catch(Exception e )
        {
            System.err.println(e);
        }
        
        
    }
    
}
