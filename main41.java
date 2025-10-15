
import java.util.Scanner;
import java.util.Random;

public class main41
{
    public static void main(String[] args)
    {
        // 0 for Rock
        // 1 for Paper
        // 2 for Scissor
        int userInput;
     do
     { 
    
        Scanner sc = new Scanner(System.in);
        System.out.println("\n0. Rock");
        System.out.println("1. Paper");
        System.out.println("2. Scissor");
        System.out.println("Enter your choice : ");
        userInput = sc.nextInt();
        if(userInput != 0 && userInput != 1 && userInput != 2)
        {
            System.out.println("Wrong choice, Please try again!!");
            continue;
        
        }

        Random rd = new Random();
        int ComputerInput = rd.nextInt(3);

        if (userInput==ComputerInput)
        {
            System.out.println("Draw");
        }
        else if(userInput == 0 && ComputerInput == 2 || userInput == 1 && ComputerInput == 0 || userInput == 2 && ComputerInput == 1 )
        {
            System.out.println("You Win");
        }
        else
        {
           System.out.println("Computer Win");
        }

        if(ComputerInput == 0)
        {
            System.out.println("Computer Choice : Rock");
        }
        else if(ComputerInput == 1)
        {
            System.out.println("Computer Choice : Paper");
        }
        else
        {
            System.out.println("Computer Choice : Scissor");
        }
     }while(userInput<Integer.MAX_VALUE);

    }
}