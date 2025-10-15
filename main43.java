                
                // *** Guess the Number ***

/*
Create a class Game, which allows a user to play "Guess the Number" game once.

   Game should have the following methods:
   - Constructor to generate the random number
   - takeUserInput() to take a user input of number
   - isCorrectNumber() to detect whether the number entered by the user is true
   - getter and setter for noOfGuesses
Use properties such as noOfGuesses(int), etc to get this task done!
*/

import java.util.Scanner;
import java.util.Random;

class game
{
    public int gnum;
    public int cnum;
    public static int count = 0;

    public game()
    {
       Random rd = new Random();
       cnum = rd.nextInt(100);
    }

    public  void setnum()
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Guess the number : ");
        gnum = sc.nextInt(); 
        count++;
    }

    public void isCorrectnum()
    {
        if(cnum == gnum)
        {
            System.out.println("\nCongratulation !! You win");
            System.out.println("\nYour score is : " + count);
        }
        else if(gnum > cnum)
        {
            System.out.println("Your number is Greater, please try again  ");
        }
        else
        {
            System.out.println("Your number is Smaller, please try again  ");
        }
    }
}

public class main43
{
    public static void main(String[] args)
    {
        game obj = new game();
        do
        {
           obj.setnum();
            
           obj.isCorrectnum();

        }while(obj.cnum != obj.gnum);
        
    }
}