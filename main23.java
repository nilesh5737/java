
                      // For loop in JAVA

public class main23
{
    public static void main(String[] args)
    {
 /*
        for(int i=1; i<=10; i++)
        {
            System.out.println(i);
        }
*/
        //Generate Odd number by using for loop
        
        int n = 10;
        System.out.println("The first 10 Odd numbers are : ");
        for(int i=0; i<n; i++)
        {
            System.out.println(2*i+1);
        }

        
        System.out.println("The first odd numbers up to 10 are : ");
        for(int i=0; i<10; i++)
        {
            int c = (2*i+1);
            if(c<=10)
            {
                System.out.println(c);
            }
        }

        for(int i=20; i>10; i--)
        {
            System.out.println(i);
        }
    }
}