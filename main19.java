
/*
Question 1: Write a program to find out whether a student is pass or fail; if it requires a total 
            of 40% and at least 33% in each subject to pass. Assume 3 subjects and take marks as 
            input from the user.

Question 2: Calculate income tax paid by an employee to the government as per the slabs mentioned below:

Income Slab	Tax
2.5L – 5.0L  	5%
5.0L – 10.0L 	20%
Above 10.0L	    30%
Note that there is not tax below 2.5L. Take the input amount as input from the user.

Question 3: Write a Java program to find out the day of the week given the number
            [1 for Monday, 2 for Tuesday … and so on!]

Question 4:Write a Java program to find whether a year entered by the user is a leap year or not.

Question 5:Write a program to find out the type of website from the URL:

            .com – commercial website
            .org – organization website
            .in – Indian website
*/ 


import java.util.Scanner ;

public class main19
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
       
       /*
                    // problem 1:
        int s1, s2, s3;
        System.out.print("Enter the marks obtained in OOP : ");
        s1 = sc.nextInt();
        System.out.print("Enter the marks obtained in FDS : ");
        s2 = sc.nextInt();
        System.out.print("Enter the marks obtained in CG : ");
        s3 = sc.nextInt();

        float avg = (s1+s2+s3)/3.0F;
        System.out.println("Total Percentage are : " + avg);

        if(avg >= 40 && s1>=33 && s2>=33 && s3>=33)
        {
             System.out.println("Congratulation !! You are pass ");
        }
        else
        {
             System.out.println("Sorry !! You are Failed ");
        }
         */

                        //    problem 2

    System.out.println("Enter your income in Lakhs per annum");
    float income = sc.nextFloat();
    float tax = 0;
    if(income<=2.5)
    {
        tax = tax + 0;      
    }
    else if(income>2.5f && income <= 5f)
    {
        tax = tax + 0.05f * (income - 2.5f);
    }
    else if(income>5f && income <= 10.0f)
    {
        tax = tax + 0.05f * (5.0f - 2.5f);
        tax = tax + 0.2f * (income - 5f);
    }
    else if(income>10.0f)
    {
        tax = tax + 0.05f * (5.0f - 2.5f);
        tax = tax + 0.2f * (10.0f - 5f);
        tax = tax + 0.3f * (income - 10.0f);
    }

    System.out.println("The total tax paid by the employee is: " + tax);

    
    
    
    
    
    /*
                   //problem 3
    
        System.out.print("Enter the number for day : ");
        int num = sc.nextInt();

        switch(num)
        {
            case 1 -> System.out.println("Monday");
            case 2 -> System.out.println("Tuesday");
            case 3 -> System.out.println("Wedensday");
            case 4 -> System.out.println("Thursday");
            case 5 -> System.out.println("Friday");
            case 6 -> System.out.println("Saturday");
            case 7 -> System.out.println("Sunday");
        }

*/





/*
                    //problem 4
                    
        System.out.print("Enter the year : ");
        int year =sc.nextInt();
        if(year%4==0)
        {
            System.out.println("Yes, It is leap year");
        }
        else
        {
            System.out.println("No, It is not leap year");
        }
*/







/*
           // Problem 5

        System.out.print("Enter the website : ");
        String website = sc.nextLine();

        if(website.endsWith(".com"))
        {
            System.out.println("this is commercial website ");
        }
        else if(website.endsWith(".in"))
        {
            System.out.println("this is indian website ");
        }
        else if(website.endsWith(".org"))
        {
            System.out.println("this is organizational website ");
        }
*/


    }
}