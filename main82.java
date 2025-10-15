

/*
Nested Try-Catch in Java
Nested try - catch
We can nest multiple try - catch blocks as follows:

Similarly, we can further nest try - catch blocks inside the nested try catch blocks.

Quick Quiz:  Write a java program that allows to keep accessing an array until a valid 
index is given by the user.

*/
import java.util.Scanner;
public class main82
{
    public static void main(String[] args)
    {
        Scanner aa = new Scanner(System.in);
        int marks[] = new int[5];
        marks[0] = 22;
        marks[1] = 46;
        marks[2] = 48;
        marks[3] = 12;
        marks[4] = 33;

        boolean flag = true;
        while(flag)
        { 
        System.out.println("Enter the value of index : ");
        int ind = aa.nextInt();
        try{
            System.out.println("Welcome !!!! ");
           
            try{
                System.out.println(marks[ind]);
                flag = false;
            }
            catch(Exception e)
            {
                System.out.println("Exception in level 2");
                 
                
            }
        }
        catch(Exception e) 
        {
            System.out.println("Exception in level 1");
        }
    }

        System.out.println("Thanks for using this program :");

    }
}