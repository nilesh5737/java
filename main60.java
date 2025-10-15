                
                 //  Practice Set
/*
1. Create an abstract class pen with methods write () and refill () as abstract methods 
2. Use the pen class from Q1 to create a concrete class fountain pen with additional method change Nib ()
3. Create a class monkey with jump ( ) and bite ( ) methods Create a class human whichinherits this monkey 
   class and implements basicanimal interface with eat ( ) and sleep methods 
4. Create a class telephone with ring( ) , lift ( ) and disconnected ( ) methods as abstract methods create 
   another class smart telephone and demonstrate polymorphism 
5. Demonstrate polymorphism using using monkey  class from Q3 
6. Create an interface TVremote and use it to inherit another interface smart TVremote 
7. Create a class TV which implements TVremote interface from Q6
*/
abstract class Pen 
{
   abstract void write();
   abstract void refill();
}

class FountainPen extends Pen
{
    void write()
    {
        System.out.println("Writting");
    }

    void refill()
    {
        System.out.println("ReFill");
    }

    void changeNib()
    {
        System.out.println("Changing the nib");
    }
}

interface BasicAnimal
{
    void eat();
    void sleep();
}

class Monkey
{
    void jump()
    {
        System.out.println("Jumping");
    }

    void bite()
    {
        System.out.println("Biting");
    }
}

class Human extends Monkey implements BasicAnimal
{
    void speak()
    {
        System.out.println("Speaking");
    }

    public void eat()
    {
        System.out.println("Eating");
    }

    public void sleep()
    {
        System.out.println("Sleeping");
    }
}

abstract class telephone
{
   abstract void ring();
   abstract void lift();
   abstract void disconect();
}

class smartphone extends telephone
{
    void ring()
    {
        System.out.println("Ringing");
    }
    void lift()
    {
        System.out.println("lifting");
    }
    void disconect()
    {
        System.out.println("Disconecting");
    }

    void Takepicture()
    {
        System.out.println("Taking picture");
    }
}


public class main60
{
    public static void main(String[] args)
    {
        // Q1 + Q2
        FountainPen obj = new FountainPen();
        obj.changeNib();

        // Q3
        Monkey m1 = new Human();
        m1.jump();
        m1.bite();
        // m1.speak();--> Cannot use speak method because the reference is monkey which does not have speak method


        BasicAnimal obj2 = new Human();
        obj2.eat();
        obj2.sleep();
       // obj2.speak();  --> Error

       // Q4
       telephone obj3 = new smartphone();
       obj3.ring();
       obj3.lift();
       obj3.disconect();
       //obj3.Takepicture() --> Error
    
    }
}