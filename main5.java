
import java.util.Scanner;

public class main5
{
    public static void main(String[] args)
    {
        System.out.println("Talking Input from user");
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the first number : ");
        float a=sc.nextFloat();
        System.out.print("Enter the Second number : ");
        float b=sc.nextFloat();
        float sum=a+b;
         System.out.print("Addition is : ");
         System.out.println(sum);

        //boolean b1=sc.hasNextInt();
        //System.out.println(b1);
        
        Scanner sp=new Scanner(System.in);
        System.out.print("Enter your name : ");
        String str=sp.nextLine();
        System.out.print("Your name is ");
        System.out.println(str);

        
    }
}

