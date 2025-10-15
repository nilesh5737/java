
/*
 Date Class In Java :
   Date class in java is available in java.util package.
   This class provides the instant in time with precision of millisecond.
 */

import java.util.*;

public class main97 {
    public static void main(String[] args) {
     //   System.out.println(Long.MAX_VALUE);
     //  System.out.println( System.currentTimeMillis());
      
     Date d = new Date();
     System.out.println(d);
     System.out.println(d.getTime());
     System.out.println(d.getDate());
     System.out.println(d.getYear());

    }
}
