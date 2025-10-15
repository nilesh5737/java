   
                            // Inheritance
/*
- Inheritance is used to borrow properties & methods from an existing class.
- Inheritance helps us create classes based on existing classes, which increases the code's reusability.
 
-> Important terminologies used in Inheritance :
    1. Parent class/superclass: The class from which a class inherits methods and attributes is 
                                known as parent class.
    2. Child class/sub-class: The class that inherits some other class's methods and attributes 
                              is known as child class.

-> Extends keyword in inheritance :
    The extends keyword is used to inherit a subclass from a superclass. 

   Syntax :
             class Subclass-name extends Superclass-name  
             {  
                  //methods and fields  
             } 
*/
/* 
class Base
{
    int x;
    
    public int getX()
    {
        return x;
    }

    public void setX(int x)
    {
        System.out.println("I am in base setting x now");
        this.x = x;
    }
}

class Derived extends Base
{
   public int y;

    public int getY()
    {
        return y;
    }

    public void setY(int y)
    {
        this.y = y;
    }

}

public class main45
{
    public static void main(String[] args)
    {
        // Creating an object of Derived class
        Derived obj = new Derived();
        obj.setX(23);
        System.out.println(obj.getX());
        obj.setY(22);
        System.out.println(obj.getY());

    }
}
*/

class A
{
    public A()
    {
        System.out.println("Default constructor of class A");
    }

    public A(int x)
    {
        System.out.println("Parameterized constructor of class A with x : "+x);
    }

    public void display()
    {
        System.out.println("Heelo ggg");
    }
}

class B extends A
{
     public B()
    {
        System.out.println("Default constructor of class B");
    }
    public B(int x, int y )
    {
       super(x);
        System.out.println("Parameterized constructor of class B with y : "+ y);
    }
    public void see()
    {
        super.display();
        System.out.println("NAme");
    }

}

public class main45
{
    public static void main(String[] args)
    {
        B obj = new B();
        // B obj1 = new B(10,20);
        obj.see();
    }
}
