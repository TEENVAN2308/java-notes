package OOPS.Encapsulation;
/*
Privacy matter
using access specifier
 */
class Human{
private int age= 11; //this values can only be used by this class .. 
private String name = "Navneet";

public void SayName(){
    System.out.println("My name is  : "+name);
}
public int getAge(){
    return age;
}
}
public class Demo {
    
    public static void main(String[] args) {
        Human obj = new Human();
        obj.SayName();
    }
}
