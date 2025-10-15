                                // STRING
/*
-A string is a sequence of characters.
-Strings are immutable and cannot be changed.
-java.lang.String class is used to create a String object.
-The string is a class but can be used as a data type.

  %d for int
  %f for float
  %c for char
  %s for string 
  
*/





import java.util.Scanner;

public class main13
{
    public static void main(String[] args)
    {
        
        String name1 = "Hello ";
        String name = new String("Nilesh Jadhav");
        System.out.println(name1 + name);

        int a = 56;
        float b = 23.5443F;
        // System.out.printf("The value of a is %d and the value of b is %.2f",a,b);
        // System.out.format("The value of a is %d and the value of b is %.2f",a,b);

       Scanner sc = new Scanner(System.in);
       String sd = "Enter your name : ";
       System.out.print(sd);
       String str = sc.nextLine();
       System.out.println(str);

    }
}