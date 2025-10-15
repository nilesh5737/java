
/*
GregorianCalendar class & TimeZone in java
GregorianCalendar class is the concrete sub-class of the Calendar class.
This class supports both the Julian and Gregorian calendar systems.

Difference between Calendar and GregorianCalendar class :
The calendar class is an abstract class. So, the instance of this class can not be instantiated. 
Therefore, we need to use the static method Calendar.getInstance() to initialize the object of the 
Calendar class :

Calendar c = Calendar.getInstance();
Since the GregorianCalendar class is a concrete subclass, it can be initialized as :

GregorianCalendar gcal = new GregorianCalendar();
Constructors of the GregorianCalendar class :
GregorianCalendar(): This constructor is used to initialize an object with the current time in the default time zone.
GregorianCalendar(int year, int month, int day): This constructor is used to initialize an object with the date-set specified as parameters in the default time zone and default locale.
GregorianCalendar(int year, int month, int day, int hours, int minutes): This constructor initializes an object with the given date and time set in the default locale and time zone.
GregorianCalendar(int year, int month, int day, int hours, int minutes, int seconds): This constructor initializes an object with the more specific time and date-set passed as a parameter in the default locale and time zone.
GregorianCalendar(Locale locale): Initializes a GregorianCalendar object with the current date and time in the default time zone and the specified locale.
GregorianCalendar(TimeZone timeZone): Initializes a GregorianCalendar object with the current date and time in the default locale and the specified time zone.
GregorianCalendar(TimeZone timeZone, Locale locale): Initializes an object with the locale and timezone passed as parameters.
Methods of the Gregorian class :
isLeapYear(int year) :
Checks if the year passed as a parameter is a leap year or not.
This method returns a boolean value.
Example :
import java.util.*;

public class CWH extends Thread{

    

 */

import java.util.GregorianCalendar;

public class main99 {
    public static void main(String[] args) {

        GregorianCalendar cal = new GregorianCalendar();
        System.out.println(cal.isLeapYear(2000));
        System.out.println(cal.isLeapYear(2021));

    }
    
}
