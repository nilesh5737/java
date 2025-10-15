
import java.util.Scanner;


class Myexception extends Exception
{
    @Override
    public String toString() {
        return  "Age not allowed less than 18";
    }

    @Override
    public String getMessage() {
         
        return "Make sure that the value of age entered is correct";
    }
}
public class main83 {
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your age");
        int age = sc.nextInt();
        if(age<18)
        {
            try
            {
                throw new Myexception();
            }
            catch(Exception e)
            {
                System.out.println(e);
            
                System.out.println(e.getMessage());
                System.out.println("Finished");
            }

            System.out.println("end of the Program");
        }
    }
}
