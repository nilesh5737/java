
                                //DateTimeFormatter in Java
/* 
This class helps us to print and parse date and time in our desired format.
The format() method of the DateTimeFormatter class is used to format the dates using our desired format.
Syntax :
public String format(DateTimeFormatter formatter)
Parameter :
The object of the formatter to be used is passed, and it can not be null.
Exception :
This method throws DateTimeException.
Return Value :
Returns the string in the format specified by the user.
*/

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class main101 {

    public static void main(String[] args) {
        LocalDateTime dt = LocalDateTime.now(); // This is the date
        System.out.println(dt);

        DateTimeFormatter df = DateTimeFormatter.ofPattern("dd/MM/yyyy -- E H:m a"); // This is the format
        DateTimeFormatter df2 = DateTimeFormatter.ISO_LOCAL_DATE;

        String myDate = dt.format(df); // Creating date string using date and format
        System.out.println(myDate);

    }
        
    
}
