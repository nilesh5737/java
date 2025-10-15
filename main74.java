
                     // Thread priority in JAVA 

/*
1. MIN_PRIORITY: Minimum priority that a thread can have. Value is 1.
2. NORM_PRIORITY: This is the default priority automatically assigned by JVM to a
                  thread if a programmer does not explicitly set the priority of that thread. Value is 5.
3. MAX_PRIORITY: Maximum priority that a thread can have. Value is 10.

Priority Methods In Java :

-setPriority():
   This method is used to set the priority of a thread. IllegalArgumentException is thrown if the 
   priority given by the user is out of the range [1,10].



- getPriority():
      This method is used to display the priority of a given thread.

Syntax :
        t1.getPriority() // Will return the priortity of the t1 thread.
*/

class mySql extends Thread
{
    public mySql(String name)
    {
        super(name);
    }

    public void run()
    {
        int i = 0;
        while(i<40)
        {
            System.out.println(this.getName());
            i++;
        }
    }
}

public class main74
{
    public static void main(String[] args)
    {
        mySql t1 = new mySql("Nilesh");
        mySql t2 = new mySql("Nilesh Jadhav");
        mySql t3 = new mySql("Nilesh Balu Jadhav");

        t3.setPriority(Thread.MAX_PRIORITY);
        t1.setPriority(Thread.MIN_PRIORITY);
        t1.start();
        t2.start();
        t3.start();

    }
}