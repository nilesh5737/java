

                             // Methods in java
/*
   - Sometimes our program grows in size, and we want to separate the logic of the main method from 
    the other methods.
   - For instance, if we calculate the average of a number pair 5 times, we can use methods to avoid 
     repeating the logic. [DRY – Don’t Repeat Yourself]
 
   - A method is a function written inside a class. Since Java is an object-oriented language, we need 
     to write the method inside some class.

Syntax of a method : 
    returnType nameOfMethod() 
    {
         //Method body
    }

Static keyword : 
 - The static keyword is used to associate a method of a given class with the class rather than the object.
 - You can call a static method without creating an instance of the class.
 - In Java, the main() method is static, so that JVM can call the main() method directly without allocating 
   any extra memory for object creation. 
 - All the objects share the static method in a class.
*/
public class main31
{
    static int add(int x, int y)    //  called by both direct and object 
    {
        int z;
        z = x + y;
        return z;
    }

    int sub(int x, int y)         //  called by only object
    {
        int w;
        w = x - y;
        return w;
    }
    public static void main(String[] args)
    {
       main31 obj1 = new main31();      // Objet creation in java
       int add_result;
       int sub_result;

       int a = 2;
       int b = 3;
       add_result = add(a,b);          // call method without object
       sub_result = obj1.sub(a,b);     // call method using object

       System.out.println("The addition is : " + add_result);
       System.out.println("The Subtraction is : " + sub_result);

    }
}