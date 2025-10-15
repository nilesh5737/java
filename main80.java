                       
                             //Try Catch Block
                             
/*
 Exceptions in Java
 An exception is an event that occurs when a program is executed dissented the normal flow of instructions.

There are mainly two types of exceptions in java:

   1) Checked exceptions - compile-time exceptions (Handle by the compiler)
   2) Unchecked exceptions - Runtime exceptions


Commonly Occurring Exceptions
Following are few commonly occurring exceptions in java:

   1) Null pointer exception
   2) Arithmetic Exception
   3) Array Index out of Bound exception
   4) Illegal Argument Exception
   5) Number Format Exception

 */
public class main80 
{
    public static void main(String[] args)
    {
        int a = 6000;
        int b = 0;

        //Without Exception handling

        // int c = a/b;
        // System.out.println("The result is : " + c);         // Program terminate

        
        // With Exception Handling
        try{
            int c= a/b;
            System.out.println("The result is : " + c);

        }
        catch(Exception n)
        {
            System.out.println("You can not divide by 0 ");
            System.out.println(n);
        }


        System.out.println("End of the program");
    }
}
