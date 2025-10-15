                      // Practice set
  /*                   
   Chapter- 14 - Practice set                  
1) Write a java program to demonstrate syntax, logical 2 runtime errors.
                      
2) Write a java program that prints "HaHa" during Arithmetic exception and "HeHe" during an Illegal argument exception.
                      
3) Write a program that allows you to given. If max retries exceed 5 print "errors".
                      
4) Modify program in Q3 to throw a custom Exception if max retries are reached. 
                      
5) Wrap the program in Q3 inside a method which throws your custom Exception.
*/                   

import java.util.*;

class Myexception extends Exception
{
    public String toString() 
    {
        return  "Age not allowed more than five wring chances";
    }
}

public class main86 
{
    public static void main(String[] args) 
    {
        //problem 1
        // syntax error  int = 7'
        int age = 23;
        int year_born = 2000-23;     // logical error
      //  System.out.println(2/0);     // Exception

        //problem 2

        try{
            int c = 666/0;
            //throw new IllegalArgumentException();
        }
        catch(ArithmeticException e)
        {
            System.out.println("hahaha");
        }
        catch(IllegalArgumentException e1)
        {
            System.out.println("Hehehe");
        }

        //problem 3

        int marks[] = new int[5];
        marks[0] = 23;
        marks[1] = 25;
        marks[2] = 26;
        marks[3] = 28;
        marks[4] = 20;
        Scanner sc = new Scanner(System.in);
        int i = 0;
        while(i<5)
        {
            
            try
            {
                System.out.println("Enter the index : ");
                int index = sc.nextInt();
                System.out.println("The value of marks[index] is : " + marks[index]);
                break;
              
            }
            catch(Exception e)
            {
                System.out.println("Invalid index ");
                i++;
            }
        
        }
        if(i>=5)
        {
            try
            {
                throw new Myexception();
            }
            catch(Exception e)
            {
                System.out.println(e);
            }
        }
    }
}

     
