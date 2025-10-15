                         
                          // variable Arguments
/*

With the help of Varargs, we do not need to overload the methods.

Syntax :
public static void foo(int … arr)
{
// arr is available here as int[] arr
}

foo can be called with zero or more arguments like this:

-> foo(7)
-> foo(7,8,9)
-> foo(1,2,7,8,9)
*/
public class main33
{
    static int sum(int ...arr)     
    //static int sum(int x,int...arr)     // Required at least one arguments
        {
            int result = 0;
            for(int a: arr)
            {
                result += a;
            }
            return result;
        }
    public static void main(String[] args)
    {
        System.out.println("The addition of  non elements : " + sum());            // result will be 0
        System.out.println("The addition of 2 and 3 is : " + sum(2,3));            // result will be 5
        System.out.println("The addition of 2,4 and 3 is : " + sum(2,4,3));        // result will be 9
        System.out.println("The addition of 2,4,5 and 3 is : " + sum(2,4,5,3));    // result will be 14
        
    }
}