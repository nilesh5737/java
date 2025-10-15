

            //               Exercize 1
/*
   Write a program to calculate the percentage of a given student in the CBSE board exam.
   His marks from 5 subjects must be taken as input from the keyboard. (Marks are out of 100)
*/

import java.util.Scanner;

public class main6
{
    public static void main(String[] args)
    {
       Scanner sc=new Scanner(System.in);
       int total_sub=500;
       int outoff=100;
       System.out.print("Enter the marks of subject 1 : ");
       int sub1=sc.nextInt();
       System.out.print("Enter the marks of subject 2 : ");
       int sub2=sc.nextInt();
       System.out.print("Enter the marks of subject 3 : ");
       int sub3=sc.nextInt();
       System.out.print("Enter the marks of subject 4 : ");
       int sub4=sc.nextInt();
       System.out.print("Enter the marks of subject 5 : ");
       int sub5=sc.nextInt();

       int total=sub1+sub2+sub3+sub4+sub5;
       float percentage=(total/500.0F)*100;

       System.out.print("Your Percentage is : ");
       System.out.print(percentage);
       System.out.println(" %");
       System.out.println("Thank You !! ");


    }
}
