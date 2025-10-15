// Practice Set on Thread

/*
Question 1: Write a program to print "Good morning" and "Welcome" continuously on the screen 
            in Java using threads.
Question 2: Add a step method in the welcome thread of question 1 to delay its execution for 200ms.
Question 3: Demonstrate gerPriority() and setPriority() methods in Java threads.
Question 4: How do you get the state of a given thread in Java?
   Answer 4: getState() method is used to get the state of a given thread in Java.
Question 5: How do you get the reference to the current thread in Java?
   Answer 5: currentThread() method is used to reference the current thread in Java.
*/

class thread1 extends Thread {
   public void run() {
      int i = 0;
      while (i < 50) {
         System.out.println("Good Morning ");
         i++;
      }
   }
}

class thread2 extends Thread {
   public void run() {
      int i = 0;
      while (i < 50) {
         try {
            Thread.sleep(200);
         } catch (Exception e) {
            System.out.println(e);
         }
         System.out.println("Welcome");
         i++;
      }
   }
}

public class main76 {
   public static void main(String[] args) {
      thread1 t1 = new thread1();
      thread2 t2 = new thread2();
      // t1.setPriority(6);
      // t2.setPriority(5);
      System.out.println(t1.getPriority());
      System.out.println(t2.getPriority());
      System.out.println(t1.getState());
      t1.start();
      t2.start();
      try {
         t1.join();
      } catch (Exception e) {
         System.out.println(e);
      }
      System.out.println(t1.getState());
      System.out.println(Thread.currentThread().getState());

   }
}