
                     // Method Overloading
/*
- In Java, it is possible for a class to contain two or more methods with the same name but with different 
  parameters. Such methods are called Overloaded methods.
- Method overloading is used to increase the readability of the program.
 
Ways to perform method overloading : 
In Java, method overloading can be performed by two ways listed below :

1. By changing the data type of the different methods
2. By changing the number of arguments accepted by the method
    
Note: Method overloading cannot be performed by changing the return type of methods.

*/
public class main32
{

        static void foo()
        {
           System.out.println("Good Morning bro!");
        }

        static void foo(int a)
        {
            System.out.println("Good morning " + a + " bro!");
        }

        static void foo(float a)     // overloading by using  changing data type
        {
            System.out.println("overloading by using defferent data type");
            System.out.println("Good morning " + a + " bro!");
        }

        static void foo(int a, int b)
        {
            System.out.println("Good morning " + a + " bro!");
            System.out.println("Good morning " + b + " bro!");
        }


    static void change(int a)     // parameter
    {
        a = 98;
    }

    static void change2(int [] arr)
    {
        arr[0] = 98;
    }
    static void tellJoke()       // void is not return anything
    {
        System.out.println("I invented a new word!\n" +
                "Plagiarism!");
    }

    public static void main(String[] args) 
    {
        // tellJoke();

        // Case 1: Changing the Integer
        //int x = 45;
        //change(x);
        //System.out.println("The value of x after running change is: " + x);

        // Case 1: Changing the Array
        // int [] marks = {52, 73, 77, 89, 98, 94};
        // change2(marks);
        // System.out.println("The value of x after running change is: " + marks[0]);


        // Method Overloading
        foo();
        foo(3000);
        foo(30.67f);
        foo(3000, 4000);          // Arguments are actual!


    }

}
                 