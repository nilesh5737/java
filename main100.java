
                         //java.time API - Classes & Methods
/*
 Date and time features in Java is primarily supported by two packages :
   java.util
   java.time
  The package java.time was added with the release of Java 8 with the aim of solving problems faced 
  by Java developers while handling date and time with java.util package such as representing a date 
  without time, etc.
 */

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
                       
public class main100 {
    public static void main(String[] args) {
        LocalDate d = LocalDate.now();
        System.out.println(d);

        LocalTime t = LocalTime.now();
        System.out.println(t);

        LocalDateTime dt = LocalDateTime.now();
        System.out.println(dt);

    }
}
