
                     //Creating a Thread by Extending Thread class
/*
Multithreading In Java :
Used to maximize the CPU utilization.
We don't want our CPU to be in a free state; for example, Func1() comes into the memory 
and demands any input/output process. The CPU will need to wait for unit Func1() to 
complete its input/output operation in such a condition. But, while Func1() completes 
its I/O operation, the CPU is free and not executing any thread. So, the efficiency 
of the CPU is decreased in the absence of multithreading. In the case of multithreading, 
if a thread demands any I/O operation, then the CPU will let the thread perform its I/O operation, 
but it will start the execution of a new thread parallelly. So, in this case, 
two threads are executing at the same time.

-> Extending Thread Class :
  To create a thread using the thread class, we need to extend the thread class. 
   Java's multithreading system is based on the thread class.
*/

class Mythread1 extends Thread
{
   public void run()
   {
     int i = 0;
     while(i<40)
     {
        System.out.println("My reading tread is running");
        System.out.println("I am happy");
        i++;
     }
   }
} 

class Mythread2 extends Thread
{
   public void run()
   {
     int i = 0;
     while(i<40)
     {
        System.out.println("My Writing tread is running");
        System.out.println("I am Sad");
        i++;
     }
   }
} 

public class main70
{
    public static void main(String[] args)
    {
        Mythread1 t1 = new Mythread1();
        Mythread2 t2 = new Mythread2();
          
        t2.setPriority(Thread.MIN_PRIORITY);
        t1.setPriority(Thread.MAX_PRIORITY);

        try{
         t1.sleep(121);
        }
        catch(Exception e)
        {
         System.out.println(e);
        }
        t1.start();
        
      //  System.out.println(t1.getState());
      //  System.out.println(t2.getState());
        t2.start();
      // System.out.println(t2.getState());
      // System.out.println(t1.getState());

        System.out.println("Is Mythread1 alive? " + t1.isAlive());
        System.out.println(t1.getState());


    }
}