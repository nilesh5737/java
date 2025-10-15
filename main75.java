                           // Thraed method

/*
 -> Join() method In Java :
   1. The join() method in Java allows one thread to wait until the execution of some other specified
      thread is completed.
   2. If t is a Thread object whose thread is currently executing, then t.join() causes the 
      current thread to pause execution until t's thread terminates.
   3. Join() method puts the current thread on wait until the thread on which it is called is dead.

->  Sleep() Method :
   1. The sleep() method in Java is useful to put a thread to sleep for a specified amount of time.
   2. When we put a thread to sleep, the thread scheduler picks and executes another thread in the queue.
   3. Sleep() method returns void.
   4. sleep() method can be used for any thread, including the main() thread also.

*/
class thread1 extends Thread
{
   public void run()
   {
    int i = 0;
    while(i<50)
    { 
      System.out.println("Good Morning ");
      i++;
    }
   }
}

class thread2 extends Thread
{
    public void run()
    {
        int i =0;
        while(i<50)
        {
           System.out.println("Good nigth");
           i++;
        }
    }
}


public class main75
{
    public static void main(String[] args)
    {
       thread1 t1 = new thread1();
       thread2 t2 = new thread2();
       t1.start();
       
       try
       {
         t1.join();
       }
       catch(Exception e)
       {
          System.out.println(e);
       }

       t2.start();

    }
}