 
                          // Dynamic method Dispatch
/*
 - Dynamic method dispatch is also known as run time polymorphism.
 - It is the process through which a call to an overridden method is resolved at runtime.
 - This technique is used to resolve a call to an overridden method at runtime rather than compile time.
 - To properly understand Dynamic method dispatch in Java, it is important to understand the concept 
   of upcasting because dynamic method dispatch is based on upcasting.

Upcasting :
  It is a technique in which a superclass reference variable refers to the object of the subclass.

  Example :
     class Animal{}  
     class Dog extends Animal{}  
     Animal a=new Dog();                  //upcasting  
*/
class phone
{
   public void showtime()
   {
    System.out.println("Time is 8 am");
   }

   public void on()
   {
      System.out.println("Turning on phone.... ");
   }
}

class Smartphone extends phone
{
    public void Music()
    {
       System.out.println("playing music");
    }

    public void on()
   {
      System.out.println("Turning on smartphone.... ");
   }
}

class main49
{
    public static void main(String[] args)
    {
          phone obj = new Smartphone();                                   // upcasting
        // Smartphone obj = new phone();         // Not allowed
           
          obj.showtime();                        // Yes allowed
          obj.on();                              // Yes allowed

       // obj.Music();                           // Not allowed
    }
}