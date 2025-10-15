

                      // Precedence and Associativity

public class main9
{
    public static void main(String[] args)
    {
        int a = 6*5-34/2;
        /*
        Highest precedence goes to * and /. They are then evaluated on the basis 
        of left to right associativity
            = 30-34/2
            = 30-17
            = 13 
        */
        int b = 60/5-34*2;
        /*
            = 12-34*2
            = 12-68
            = -56
        */

        System.out.println(a);
        System.out.println(b);

        int c = 0;
        int d = 10;

        int e = (4*c*d)/(2*d);
        System.out.println(e);
        
    }
}