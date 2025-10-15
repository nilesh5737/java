            
            //Calendar Class in Java


/*
 Calendar Class in Java
 - The calendar class in java provides the methods that helps in converting date between a specific 
   instant in time.
 - It is an abstract class.
 - Since it is an abstract class, we can not create an instance of this class with the help of a constructor.
 - We use the static method Calender.getInstance() in order to implement a sub-class.
 */

import java.util.Calendar;

public class main98 {
    public static void main(String[] args) {
        Calendar c = Calendar.getInstance();
        System.out.println(c.getCalendarType());
        System.out.println(c.getTimeZone());
        System.out.println("Current minute is :"+ c.get(Calendar.MINUTE));
        System.out.println("Current second is :"+ c.get(Calendar.SECOND));
        System.out.println(c.getTime());
        System.out.println("Current Date is :"+ c.get(Calendar.DATE));
    }
    
}
