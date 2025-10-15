
                   // if else and SWITCH CASE

/*
Switch Case-Control Instruction

-Switch-Case is used when we have to make a choice between the number of alternatives 
 for a given variable.
-Var can be an integer, character, or string in Java.
-Every switch case must contain a default case. The default case is executed when all the 
 other cases are false.
-Never forget to include the break statement after every switch case 
 otherwise the switch case will not terminate.
*/

import java.util.Scanner;

public class main18
{
    public static void main(String[] args)
    {
     /*   
        int marks;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your marks");
        marks = sc.nextInt();

        if(marks>90)
        {
            System.out.println("Exellent");
        }
        else if(marks>70)
        {
            System.out.println("Very Good");
        }
        else if(marks>50)
        {
            System.out.println("Good");
        }
        else
        {
            System.out.println("Poor");
        }

        */
      
        System.out.println("Enter the name of student for Feedback");
        Scanner sc1 = new Scanner(System.in);
        String var1 =  sc1.nextLine();

        switch(var1)
        {
            case "Shubham":
               System.out.println("Shubam is Good boy");
               break;
            case "Sourabh":
               System.out.println("Sourabh is bad boy");
               break;
            case "Manisha":
               System.out.println("Manisha is clever girl");
               break;
            default :
               System.out.println("Please Enter Correct Choice");
        }
    } 

}