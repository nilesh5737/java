
    
                     // Practice set 5
/*                    
Question 1: Write a program to print the following pattern :
* * * *
* * *
* *
*
Question 2: Write a program to sum first 10 even numbers using a while loop.
Question 3: Write a program to print the multiplication table of a given number n.
Question 4: Write a program to print a multiplication table of 10 in reverse order.
Question 5: Write a program to find the factorial of a given number using while loops.
Question 6: Write a program to calculate the sum of the numbers occurring in the multiplication table of 8.
Question 7 :A do-while loop is executed:
       At least once
       At least twice
       At most once
Ans = At least once
*/ 

import java.util.Scanner;
public class main25
{
    public static void main(String[] args)
    {
 //       Scanner sc= new Scanner(System.in);
/*
        // problrm 1

        int n=4;
        for(int i=n; i>0; i--)
        {
            for(int j=0; j<i; j++)
            {
                System.out.print("*");
                System.out.print(" ");
            }

            System.out.println(" ");
        }
*/
/*   
        // Problem 2

        int i = 0;
        int sum=0;
        while(i<10)
        {
            int even_num = 2*i;
            System.out.print(even_num  + " ");
            sum=sum + even_num;
            i++;
            
        }
        System.out.println();
        System.out.println("The sume of first 10 even number is : " + sum);
*/

        //Problem 3
/*  
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter the Number: ");
        int a = sc.nextInt();
        for(int i=1; i<=10; i++)
        {
            System.out.printf("%d x %d = %d\n", a,i,a*i);
        }
  
*/

        //Problem 4

        Scanner sc= new Scanner(System.in);
        System.out.print("Enter the Number: ");
        int b = sc.nextInt();
        for(int i=10; i>=1; i--)
        {
            System.out.printf("%d x %d = %d\n", b,i,b*i);
       }

/*
       // Problem 5

       System.out.print("Enter the Number: ");
       int c = sc.nextInt();
       int fact = 1;
       int i = c;
       while(i>=1)
       {
        fact *= i;
        i--;
       }
       System.out.println(fact);
*/
/*  
    // problem 6
     
    int s = 8;
    int sum=0;
    for(int i=1; i<=10; i++)
    {
        System.out.print(8*i + " ");
        sum += (8*i);
    }
    System.out.println("\nThe sum of numbers in occuring in the multiplicatin table of 8 is : " + sum);
*/
    }
}