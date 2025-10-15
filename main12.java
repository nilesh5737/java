
                          // Practice set 2

/*
1. What will be the result of the following expression:
      float a = 7/4 * 9/2
2. Write a java program to encrypt a grade by adding 8 to it. Decrypt it to show the correct grade.

3. Use comparison operators to find out whether a given number is greater than the user 
   entered number or not.

4. Write the following expression in a java program:
    (v^2-u^2)/2pq

5. Find the value of 'a' in expression given below :
     int a = 7*49/7 + 35/7
*/
import java.util.Scanner;
public class main12
{
    public static void main(String[] args)
    {
        float a = 7/4.0F * 9/2.0F;
        System.out.println(a);

        char grade = 'B';
        grade = (char)(grade+8);
        System.out.println(grade);
        //Decrypting the name
        grade = (char)(grade-8);
        System.out.println(grade);

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number : ");
        int num = sc.nextInt();
        if(num>20)
        {
            System.out.println("Greater");
        }
        else
        { 
        System.out.println("Smaller");
        }

     /*
        int u = 7;
        int v = 3;
        int p = 2;
        int q = 1;
        int w = (u^2-v^2)/(2pq);
        System.out.println(w);

    */ 

      System.out.println(7*49/7 + (35/7));
      System.out.println(2^3);
    }
}