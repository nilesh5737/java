
                                         //Constructors in Thread class in Java
/*

The Thread class 
Below are the commonly used constructors of the thread class: 

Thread ( ) 
Thread ( string ) 
Thread ( Runnable r )
Thread ( Runnable r, String name )
 
*/
class Mythr extends Thread
{
    public Mythr(String name)
    {
        super(name);
    }
    public void run()
    {
        System.out.println("Constructor in Java ");
    }
}

public class main73
{
    public static void main(String[] args)
    {
        Mythr t1 = new Mythr("Suhas");
        Mythr t2 = new Mythr("Mohite");
         t1.start();
         t2.start();
        System.out.println("The id of the thread1 is " + t1.getId());
        System.out.println("The Name of the thread1 is " + t1.getName());
        System.out.println("The id of the thread2 is " + t2.getId());
        System.out.println("The Name of the thread2 is " + t2.getName());
    }
}