package BASICS.WrapperClass;

public class Wrapper_equal_equal_operator {
    //== compares reference not the datatype
    static Integer a =100;
    static Integer b = 100;
    static Integer c =128;
    static Integer d = 128;
    public static void main(String[] args) {
     
        boolean whataorb= a==b;
        System.out.println(whataorb);
        boolean whatcord= c==d;
        System.out.println("value of the reference of c: "+c.toString());
        System.out.println("value of d "+d.toString());
        System.out.println(whatcord);
    }
}
