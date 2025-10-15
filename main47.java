

                          //  this and super keyword

/*
 -> this keyword 
  this is a way for us to reference an object of the class which is being created/referenced.
  It is used to call the default constructor of the same class.
  this keyword eliminates the confusion between the parameters and the class attributes with the same name.

-> Super keyword 
  1. A reference variable used to refer immediate parent class object.
  2. It can be used to refer immediate parent class instance variable.
  3. It can be used to invoke the parent class method. 
*/
class time
{
    int a;

    public time()
    {
        System.out.println("Hello");
    }

    public int getA()
    {
        return  a;
    }

    time(int a)
    {
        this();
        this.a = a;
    }

}

class time1 extends time
{
   time1(int x)
   {
      super(x);
      System.out.println("I am a construcotr ");
   }

}

public class main47
{
    public static void main(String[] args)
    {
          time obj = new time(23);
          System.out.println(obj.getA());
          time1 obj1 = new time1(44);
          System.out.println(obj1.getA());
    }
}