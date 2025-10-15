

                           // Method Overriding
/*
   - If the child class implements the same method present in the parent class again, 
     it is know as method overriding.
   - Method overriding helps us to classify a behavior that is specific to the child class.
   - The subclass can override the method of the parent class only when the method is not declared as final. 
*/

class A
{
  public int a;

  public void math1()
  {
    System.out.println("I am a method in class A");
  }
}

class B extends A
{
    public void math1()                 // Overriding
  {
    System.out.println("I am a method in class B..... Overriding is Done !!!");
  }
}

class main48
{
    public static void main(String[] args)
    {
        A obj1 = new A();
        obj1.math1();
        B obj = new B();
        obj.math1();
         
    }
}
