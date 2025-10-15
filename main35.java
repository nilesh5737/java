
                       // Practice set on Method
/*
  1. Write a Java method to print the multiplication table of a number n.
  2. Write a program using functions to print the following pattern:
    *
    **
    ***
    ****
  3. Write a recursive function to calculate the sum of first n natural numbers.
  4. Write a function to print the following pattern:
    ****
    ***
    **
    *
5. Write a function to print the nth term of the Fibonacci series using recursion.
6. Write a function to find the average of a set of numbers passed as arguments.
7. Repeat problem 4 using Recursion.
8. Repeat problem 2 using Recursion.
9. Write a function to convert Celsius temperature into Fahrenheit.
10. Repeat problem 3 using an iterative approach.
*/
public class main35
{
    // Problem 1
    static void multi_table(int n)
    {
        for(int i=1; i<=10; i++)
        {
            System.out.printf("%d x %d = %d\n",n,i,(n*i));
        }
    }

    // Problem 2
    static void pattern1()
    {
        for(int i = 1; i<5 ;i++)
        {
            for(int j=0;j<i;j++)
            {
                System.out.print("* ");
            }
            System.out.println();
        }
    }

    // Problem 3
    static int sum(int n)
    {
        // Base condition
        if(n==1)
        { 
          return 1;
        }
        return n + sum(n-1);
    }
     
    //Problem 4
    static void pattern2()
    {
        for(int i = 4; i>0; i--)
        {
            for(int j=0; j<i; j++)
            {
                System.out.print("* ");
            }
            System.out.println();
        }
    }

    // Problem 5
    static int fib(int n)
    {
        /*if(n==1)
        {
            return 0;
        }
        else if(n==2)
        {
            returns 1;
        }*/
        if(n==1 || n==2)
        {
            return n-1;
        }
        else
        {
            return fib(n-1) + fib(n-2);
        }
    }
    
     // Problem 6
     static int average(int ...arr)
     {
        int sum = 0;
        for(int element: arr)
        {
            sum += element;
        }
        int avg = sum/arr.length;
        return avg;
     }
/*
     //Problem 7
     static void pattern2_rec(int n)
    {
         if(n>0)
         {
          for(int i=0; i<n; i++)
          {
            System.out.print("* ");
            pattern1_rec(n-1);
          }
          System.out.println();
          
         }
    }
*/


     // Problem 8
     static void pattern1_rec(int n)
    {
         if(n>0)
         {
          pattern1_rec(n-1);
          for(int i=0; i<n; i++)
          {
            System.out.print("* ");
          }
          System.out.println();
         }
    }

    // Problem 9
    static float convertor(int c)
    {
        float result;
        result = (c * 9f/5f) + 32f;
        return result;
    }
    
    //Problem 10
    static int sum_iterative(int n)
    {
        int sum = 0;
        for(int i=1;i<=n; i++)
        {
            sum += i;
        }
        return sum;
    }

    public static void main(String[] args)
    {
      System.out.println("The multiplication Table of 5 is : ");
      multi_table(5);
      System.out.println("The Solution pattern1 : ");
      pattern1();
      System.out.println("The Addition of first 5 natural number is : " + sum(5));
      System.out.println("The Solution pattern2 : ");
      pattern2();
      System.out.println("The 7th fibinacci number is : " + fib(7));
      System.out.println("The average of 2, 3, 5, 10 is : " + average(2,3,5,10));
      //System.out.println("The Solution of pattern 2 by using recursion :");
      //pattern2_rec(4);
      System.out.println("The Solution of pattern 1 by using recursion :");
      pattern1_rec(4);
      System.out.println("The conversion of 32 celcius to fahrenheit is : " + convertor(32));
      System.out.println("The Addition of first 5 natural number by using iterative method is : " + sum_iterative(5));
      
    
    }
}