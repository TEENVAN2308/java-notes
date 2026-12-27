package DSA_01_Basics.recursion;

/*
what is fibonacci 
the current number is equals to the value of the sum of its previous two numbers . 
0 + 1 = 1
1 + 1 = 2
1 + 2 = 3
.... and so on   

using simple methods --> print a = 0 and  b= 1 .. then print c=a+b ... then a=b .. b = c   then print c    

2. using recursion 


*/
public class fibonacci_using_recursion {
    public static void main(String[] args) {
        //fibonacci using recursion
        System.out.println(fib(4));
        

    }
    public static int fib(int n)
    {
        
        if(n==1)
            return 0;
        if(n==2)
            return 1;
        int sum = fib(n-1)+fib(n-2); // fib(3) + fib(2)
        return sum;

    }


}
