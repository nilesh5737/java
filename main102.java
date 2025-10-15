                      
                      // Advanced Java Practice set
/*   

Question 1: Create an ArrayList and store the names of ten students inside it. Print it using a for each loop.
Question 2: Use the Date class in Java to print the time in the following format : 21:47:02.
Question 3: Repeat question number 2 using the Calendar class.
Question 4: Repeat question number 2 using java.time API.
Question 5: Create a Set in java. Try to store the duplicate values elements inside this set and verify 
            that only one instance is stored.

*/ 
import java.util.Date;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashSet;
import java.util.Scanner;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;


public class main102 {
     
    public static void main(String[] args) {
        //Quetion 1
        /* 
        ArrayList ar = new ArrayList();
        Scanner sc = new Scanner(System.in);
        for(int i = 0;i<10; i++)
        { 
            System.out.println("Enter the name of Student no. :" + (i+1));
            String name = sc.nextLine();
            ar.add(name);
        }
        System.out.println(ar.size());
        */

        //Question 5
        HashSet<Integer> set = new HashSet<>();
        set.add(12);
        set.add(9);
        set.add(23);
        set.add(23);

        System.out.println(set);
         
        //Question 2
        Date d = new Date();
        System.out.println(d.getHours() + ":" + d.getMinutes() + ":" + d.getSeconds());
        
        //Question 3
        Calendar c = Calendar.getInstance();
        System.out.println(c.get(Calendar.HOUR_OF_DAY) + ":" + c.get(Calendar.MINUTE) + ":" + c.get(Calendar.SECOND));
         
        //Question 4
        LocalDateTime dt = LocalDateTime.now(); // This is the date
                DateTimeFormatter df = DateTimeFormatter.ofPattern("H:m:s"); // This is the format
                String myDate = dt.format(df); // Creating date string using date and format
                System.out.println(myDate);

    }
    
}
