

                        // constructor in inheritance
/*

When a drived class is extended from the base class, the constructor of the base class is executed 
first followed by the constructor of the derived class. 
For the following Inheritance hierarchy , the constructors are executed in the order:
  C1- Parent 
  C2 - Child 
  C3 - Grandchild 

Constructors during constructor overloading :

    -  When there are multiple constructors in the parent class, the constructor without any parameters 
       is called from the child class.
    -  If we want to call the constructor with parameters from the parent class, we can use the super keyword.
       super(a, b) calls the constructor from the parent class which takes 2 variables
*/
class Base
{
    int x;
    
    Base()                                 // Constructor
    {
        System.out.println("I am a consructor in Base class");
    }

    Base(int a)                                  
    {
        System.out.println("I am an overloaded constructor with value of x as: " + a);
    }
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

    Derived()
    {
        //super(12);
        System.out.println("I am a consructor in derived class");
    }

    Derived(int x,int y)
    {
        super(x);
        System.out.println("I am an overloaded constructor of Derived with value of y as: " + y);
    }

     
}
class ChildOfDerived extends  Derived
{
    ChildOfDerived(){
        System.out.println("I am a child of derived constructor");
    }
    ChildOfDerived(int x, int y, int z){
        super(x,y);
        System.out.println("I am an overloaded constructor of Derived with value of z as: " + z);
    }
}

public class main46
{
    public static void main(String[] args)
    {
        // Creating an object of Derived class
        //Derived obj = new Derived(56, 78);
         ChildOfDerived obj2 = new ChildOfDerived(21,56,32);
    }
}

