        
/*
Steps To Create A Java Thread Using Runnable Interface:
 1. Create a class and implement the Runnable interface by using the implements keyword.
 2. Override the run() method inside the implementer class.
 3. Create an object of the implementer class in the main() method.
 4. Instantiate the Thread class and pass the object to the Thread constructor.
 5. Call start() on the thread. start()will call the run()method.

->Runnable Interface Vs Extending Thread Class :
Since we've discussed both the ways to create a thread in Java. There might be a question in your
mind that should we use the Runnable interface or Thread class to implement a thread in Java. 
Let me answer this question for you. The Runnable interface is preferred over extending the Thread 
class because of the following reasons :

1. As multiple inheritance is not supported in Java, it is impossible to extend the Thread class 
   if your class had already extended some other class.
2. While implementing Runnable, we do not modify or change the thread's behavior.
3. More memory is required while extending the Thread class because each thread creates a unique object.
4. Less memory is required while implementing Runnable because multiple threads share the same object.

*/
class Mythread1 implements Runnable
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

class Mythread2 implements Runnable
{
    public void run()
   {
     int i = 0;
     while(i<40)
     {
        System.out.println("My Writing tread is running !!!!!!!!");
        System.out.println("I am Sad");
        i++;
     }
   }
}

public class main71
{
    public static void main(String[] args)
    {
        Mythread1 obj1 = new Mythread1();
        Thread t1 = new Thread(obj1);

        Mythread2 obj2 = new Mythread2();
        Thread t2 = new Thread(obj2);
      
        t2.setPriority(Thread.MAX_PRIORITY);
      
        //t1.start();
        t2.start();

        System.out.println(t1.getPriority());
       
    }
}