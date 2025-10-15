
                             // Constructor
/*
-> Constructors in Java :
    -Constructors are similar to methods,, but they are used to initialize an object.
    -Constructors do not have any return type(not even void).
    -Every time we create an object by using the new() keyword, a constructor is called.
    -If we do not create a constructor by ourself, then the default constructor(created by Java compiler) 
     is called.
     
-> Rules for creating a Constructor :
    1. The class name and constructor name should be the same.
    2. It must have no explicit return type.
    3.It can not be abstract, static, final, and synchronized.

-> Types of Constructors in Java :
   There are two types of constructors in Java :
 1. Defaut constructor : A constructor with 0 parameters is known as default constructor.
 2. Paramerterized constructor : A constructor with some specified number of parameters is known as a 
                                 parameterized constructor.
*/
class student
{
    int roll_no;
    String name;

    public student()           // Default Contructor
    {
        roll_no = 53;
        name = "Tushar Mandave";
    }

    public student(int a, String b)   // Parameterized Constructor
    {
         roll_no = a;
         name = b;

    }

    public student(String x)
    {
        // roll_no = 32;
        name = x;
    }

    public void getData()
    {
          System.out.println("Roll no.: " + roll_no);
          System.out.println("Name    : " + name);
    }

     
}

public class main42
{
   public static void main(String[] args)
   {
   // student obj1 = new student();                   // called to Default constructor
   // student obj1 = new student(34,"Nikhil Dhumal");   // called to parameterizrd constructor
    student obj1 = new student("Nikhil Dhumal");
    obj1.getData();
   }
}