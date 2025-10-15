


                        // Increment and Decrement Operator
/*
     Result = byte + short -> integer
     Result = short + integer -> integer
     Result = long + float -> float
     Result = integer + float -> float
     Result = character + integer -> integer
     Result = character + short -> integer
     Result = long + double -> double
     Result = float + double -> double
*/

public class main10
{
    public static void main(String[] args)
    {
        /*

        byte x = 5;
        int y = 6;
        short z = 8;
        int a = y+z;
        float b = 6.23F + x;
        System.out.println(b);

        */

        // Increment and Decrement Operator
        int p = 6;
        int b = p++;  // First b is assinged i(56) then p is incremented
        int j = 67;
        int c = ++j;  // First j is incremented then c is assinged j(68)

        int i = 56;
        System.out.println(i++);
        System.out.println(++i);
        System.out.println(i--);
        System.out.println(--i);
        int y = 8;
        System.out.println(++y * 8);
        char ch = 'P';
        System.out.println(++ch);
        

    }
}