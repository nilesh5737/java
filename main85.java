
                             //Finally Block

/*
 
Java finally block
Finally block contains the code which is always executed whether the exception is handled or not.
It is used to exception is handled or not.
It is used to execute code containing instructions to release the system resources, close a connection etc. 

*/
public class main85 
{
    public static int greet()
    {
        try{
            int a = 5;
            int b = 2;
            int c = a/b;
            return c;
        }
        catch(Exception e)
        {
            System.out.println(e);
        }
        finally
        {
            System.out.println("Cleanning up resources....This is the end of this Function");
        }
        return -1;
    }

    public static void main(String[] args)
    {
        //int k = greet();
        System.out.println(greet());

        int  a = 10;
        int b = 0;
        while(true)
        {
            try{
                System.out.println(a/b);
            }
            catch(Exception e)
            {
                System.out.println(e);
                break;
            }
            finally
            {
                System.out.println("I am finally for value of b = "+ b);
            }
            b--;
        }
    }
    
}
