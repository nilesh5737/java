
                          // Abstrct class and method
/*

What does Abstract mean? 
 - Abstract in English means existing in through or as an idea without concrete existence.

Abstract class :
An abstract class cannot be instantiated.
Java requires us to extend it if we want to access it.
It can include abstract and non-abstract methods.
If a class includes abstract methods, then the class itself must be declared abstract, as in: 

    public abstract class phone_Model 
    {
        abstract void switch off (); 
        || more code 
    }

Abstract class are used when we want to achieve security & abstraction
(hide certain details & show only necessary details to the user)

-> Abstract method : 
   - A method that is declared without implementation is known as the abstract method.
   - An abstract method can only be used inside an abstract class.
   - The body of the abstract method is provided by the class that inherits the abstract class 
     in which the abstract method is present.
   
*/
abstract class parent
{
    parent()
    {
        System.out.println("I am constructor of parent class");
    }

   abstract public void greet1();             // Abstract method
   abstract public void greet2();

}

class child1 extends parent
{
    public void greet1()
    {
        System.out.println("Good morning");
    }

    public void greet2()
    {
        System.out.println("Good Afternoon");
    }
    
}

abstract class child2 extends parent
{
    public void say()
    {
        System.out.println("Good nigth");
    }
}

class main53
{
    public static void main(String[] args)
    {
        //parent obj = new parent();     //we can not create object of abstract class
        child1 obj1 = new child1();
        obj1.greet1(); 
        obj1.greet2(); 
    }
}