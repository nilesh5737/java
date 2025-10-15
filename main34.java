
                          // Java Recursion
/*
  - In programming, recursion is a technique through which a function calls itself.
  - With the help of recursion, we can break down complex problems into simple problems.

    Example: Factorial of a number
    
       factorial(n) = n*factorial(n-1)                 [n >= 1]
*/
public class main34
{
    //factorial(n) = n * n-1 *.....1
    //factorial(5) = 5*4*3*2*1
    //factorial(0) = 1
    static int factorial(int n)
    {
        if(n==0 || n==1)
        {
            return 1;
        }
        else
        {
           return n * factorial(n-1);
        }
    }

    static int factorial_iterative_method(int n)
    {
        int result = 1;
        if(n==0 || n==1)
        {
            return 1;
        }
        else
        {
            for(int i=n; i>0; i--)
            {
                result *= i;
            }
            return result;

        }
    }

    static void fun1(int n)
    {
        if(n>0)
        {
            fun1(n-1);
            System.out.print(n + " ");
        }
    }

    static void fun2(int n)
    {
        if(n>0)
        {
            System.out.print(n + " ");
            fun2(n-1);
        }
    }

    public static void main(String[] args)
    {
       int x = 5;
       System.out.println("The value of " + x + " factorial is : " + factorial(x));
       System.out.println("The value of " + x +  " factorial is : " + factorial_iterative_method(x));
       System.out.println("The number 1 to 5 are : ");
       fun1(x);
       System.out.println("\nThe number 5 to 1 are : ");
       fun2(x);
    }
} 