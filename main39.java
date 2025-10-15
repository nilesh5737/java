      
                          // Practice set on class
/*
 1. Create a class Employee with the following properties and methods:
    -Salary (property) (int)
    -getSalary (method returning int)
    -name (property) (String)
    -getName (method returning String)
    -setName (method changing name)
 2. Create a class cellphone with methods to print “ringing…”, “vibrating…”, etc.
 3. Create a class Square with a method to initialize its side, calculating area, perimeter etc.
 4. Create a class Rectangle & problem 3.
 5. Create a class TommyVecetti for Rockstar Games capable of hitting (print hitting…), running, firing, etc.
 6. Repeat problem 4 for a circle.
*/
//problem 1
class Employee
{
   int salary;
   String name;

   public int getsalary()
   {
    return salary;
   }

   public String getname()
   {
    return name;
   }

   public void setname(String n)
   {
    name = n;
   }
}

//problem 2
class Cellphone
{

    public void ringing()
    {
        System.out.println("Ringing....");
    }

    public void vibratting()
    {
        System.out.println("Vibratting....");
    }
}

//problem 3
class squre
{
  int side;

  public int area()
  {
    return side*side;
  }

  public int perimeter()
  {
    return 4*side;
  }
}

//problem 4
class rectangle
{
  int length;
  int bridth;

  public int area()
  {
    return length*bridth;
  }

  public int perimeter()
  {
    return ((2*length) + (2*bridth));
  }
}

//problem 5
class Tommy
{
    public void hit()
    {
        System.out.println("Hitting the enemey");
    }

    public void run()
    {
        System.out.println("Running from the enemey");
    }

    public void fire()
    {
        System.out.println("Firing on the enemey");
    }
}

//problem 6
class circle
{
  float radius;
  double pi = 3.14;

  public double area()
  {
    return (pi*radius*radius);
  }

  public double perimeter()
  {
    return (2*pi*radius);
  }
}

public class main39
{
    public static void main(String[] name)
    {
        //problem 1
        Employee obj1 = new Employee();
        obj1.salary = 78;
        obj1.setname("Nilesh jadhav");

        System.out.println(obj1.getsalary());
        System.out.println(obj1.getname());

        //problem 2
        Cellphone obj2 = new Cellphone();
        obj2.ringing();
        obj2.vibratting();

        // problem 3
        squre obj3 = new squre();
        obj3.side = 5;
        System.out.println("Area is : " + obj3.area());
        System.out.println("Perimeter is : " + obj3.perimeter());

        //problem 4
        rectangle obj4 = new rectangle();
        obj4.length = 5;
        obj4.bridth = 2;
        System.out.println("Area of Rectangle is : " + obj4.area());
        System.out.println("Perimeter of rectengle is : " + obj4.perimeter());

 
        // problem 5
        Tommy obj5 = new Tommy();
        obj5.hit();
        obj5.run();
        obj5.fire();
        
        //problem 6
        circle obj6 = new circle();
        obj6.radius = 5;
        System.out.println("Area of Circle is : " + obj6.area());
        System.out.println("Perimeter of Circle is : " + obj6.perimeter());


    }
}