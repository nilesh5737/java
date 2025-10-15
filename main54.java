
                     // Interface in java
/*
- Just like a class in java is a collection of the related methods, an interface in java is a 
  collection of abstract methods.
- The interface is one more way to achieve abstraction in Java.
- An interface may also contain constants, default methods, and static methods.
- All the methods inside an interface must have empty bodies except default methods and static methods.
- We use the interface keyword to declare an interface.
- There is no need to write abstract keyword before declaring methods in an interface because an interface 
  is implicitly abstract.
- An interface cannot contain a constructor (as it cannot be used to create objects)
- In order to implement an interface, java requires a class to use the implement keyword.
*/

interface Bicycle 
{ 
    public void applybrake(int decrement); 
    public void speedup(int increment);
}

class Avoncycle implements Bicycle
{
    int speed = 7 ; 
    public void applybrake(int decrement) 
    {
      speed = speed - decrement ;
      System.out.println("Speed " + speed);
    }

    public void speedup(int increment)
    { 
        speed = speed + increment ; 
        System.out.println("Speed " + speed);
    }
}

class main54
{
    public static void main(String[] args)
    {
        Avoncycle obj = new Avoncycle();
        obj.applybrake(2);
        obj.speedup(1);
    }
}