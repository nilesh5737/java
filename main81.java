
                       // Handling Specific Exceptions in Java

/*
Handling specific Exceptions
In java, we can handle specific exceptions by typing multiple catch blocks.

*/
import java.util.Scanner;
public class main81 {

    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        int marks[] = new int[5];
        marks[0] = 22;
        marks[1] = 46;
        marks[2] = 48;
        System.out.print("Enter the array Index : ");
        int ind = sc.nextInt();

        System.out.print("Enter the number you want to divide the value with: ");
        int num = sc.nextInt();

        try{
            System.out.println("The value at array index enterd is: " + marks[ind]);
            System.out.println("The value of array-value/number is: " + marks[ind]/num);

        }
        catch(ArrayIndexOutOfBoundsException e1)
        {
            System.out.println("wrong index enterd !!, please index entered between 1-5...");
            System.out.println(e1);
        }
        catch(ArithmeticException e2)
        {
            System.out.println("You can not divide by 0 !!!, Please try again ");
            System.out.println(e2);
        }

        catch(Exception e3)
        {
            System.out.println("Some other Exception occured ");
            System.out.println(e3);
        }


        System.out.println("End of the program");




    }
}
