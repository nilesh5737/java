

                                       //Throw vs Throws in Java
/*                                        
-> The Throw Keyword:
   The throw keyword is used to throw an exception explicitly by the programmer

    if (b==0) 
    {
       throw new ArithmeticException("Div by 0");
    }
    else
    {
        return a/b ;
    }

    In a similar manner, we can throw user defined exceptions:                                              

      throw new My Exception ( "Exception throw" );


-> The throws Keyword

Throws java throws keyword is used to declare an exception.
This gives an information to the programmer that there might be an exception so its better 
to be prepared with a try catch block!

    public void calculate (int a, int b) throws IOException 
    {
            // code
    }

*/


class Exception_1 extends Exception 
{
    @Override
    public String toString() 
    {
        return "Radius can not be negative";
    }

    @Override
    public String getMessage() 
    {
        return "Radius can not be negative";
    }

}

public class main84 
{

    public static double area(int r) throws Exception_1 
    {
        if (r < 0) 
        {
            throw new Exception_1();
        }

        double result = Math.PI * r * r;
        return result;
    }

    public static int divide(int a, int b) throws ArithmeticException
    {
        int result = a / b;
        return result;
    }

    public static void main(String[] args) 
    {
        try 
        {
            //divide(6,0);
            double ar = area(-6);
            System.out.println(ar);
        } 
        catch (Exception e) 
        {
            System.out.println(e);
        }

    }

}
