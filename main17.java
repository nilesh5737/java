
                  //                   Logical opeartoer
/*
-Relational Operators in Java : 
Relational operators are used to evaluate conditions (true or false) inside the if statements. 
Some examples of relational operators are:

1. == (equals)
2. >= (greater than or equals to)
3. > (greater than)
4. < (less than)
5.<= (less than or equals to)
6. != (not equals)
Note: ‘=’ is used for an assignment whereas ‘==’ is used for equality check. 
The condition can be either true or false.

Logical Operators : 
Logical operators are used to provide logic to our Java programs.
There are three types of logical operators in Java :
1. && - AND
2. || - OR
3. ! – NOT
*/



public class main17
{
    public static void main(String[] args)
    {
        System.out.println("For logiacal AND.....");
        boolean a = true;
        boolean b = false;
        if(a && b)
        {
            System.out.println("TRUE");
        }
        else
        {
           System.out.println("FALSE");
        }



        System.out.println("For logiacal OR.....");
        boolean a1 = true;
        boolean b1 = false;
        if(a1 || b1)
        {
            System.out.println("TRUE");
        }
        else
        {
           System.out.println("FALSE");
        }



        System.out.println("For logiacal NOT.....");
        boolean a2 = true;
        boolean b2 = false;
        System.out.println("Not (A2) is " + !a2);
        System.out.println("Not (B2) is " + !b2);

    }
}