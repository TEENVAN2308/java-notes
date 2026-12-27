package DSA_01_Basics.recursion;

/**
 * recursion -- a function calling itself again and again -- with a return
 * statement so that it doesn't get into infinite loop
 */
public class recursion {

    public static void main(String[] args) {

        // 1. Print number from n to 1 using recursion.
        //printNumDescendingOrder(10);
        // 2. Print number from 1 to n using recursion.
        //printNumAscendingOrder(10);

        // 3. Multiplication table for 2 
        //printMultiplicationTable(2,10);

        // 4. sum of all numbers;
       System.out.println( sumOfAllNumbers(5));
        
    }

    public static void printNumDescendingOrder(int num) {
        if (num == 1) {
            System.out.println(1+" ");
            return;
        }
        System.out.print(num+" ");
        printNumDescendingOrder(num - 1);
    }

    public static void printNumAscendingOrder(int n) {
        if (n == 1) {
            System.out.print(1 + " ");
            return;
        }

        printNumAscendingOrder(n - 1);//4--3--2--print --1
        System.out.print(n + " ");
    }
    public static void printMultiplicationTable(int num, int times)
    {
        if(times==1)
        {
            System.out.println(2);
            return;
        }
        int res = num*times;
        printMultiplicationTable(num,times-1);//2*9...2*2--2*1=2 
        System.out.println(res);

    }
    public static int sumOfAllNumbers(int num)
    {
        int sum =0;
        if(num==0)
        {
           return 0; 
        }
         sum = num + sumOfAllNumbers(num-1);
         System.out.println("num "+num+" + prev_num "+(num-1)+" = sum : "+sum);
        return sum;
    }
}