
                                   //Practice Set
/*
1 Write a Java program to convert a string to lowercase.
2 Write a Java program to replace spaces with underscores.
3 Write a Java program to fill in a letter template which looks like below:
4 Write a Java program to detect double and triple spaces in a string.
5 Write a program to format the following letter using escape sequence characters.
     Letter = “Dear Harry, This Java Course is nice. Thanks”
*/
public class main15
{
    public static void main(String[] args)
    {
        // Problem 1
        String a1 = "Nilesh Jadhav";
        String a2 = a1.toLowerCase();
        System.out.println(a2);

        //Problem 2
        String text = "To Lower case";
        text = text.replace(" ","_");
        System.out.println(text);

        //Problem 3
        String letter = "Dear <|name|>, Thanks a lot";
        letter = letter.replace("<|name|>","Nilesh");
        System.out.println(letter);
        
        //Problem 4
        String mystring = "This string contains double  and triple space";
        System.out.println(mystring.indexOf("  "));
        System.out.println(mystring.indexOf("   "));

        //Problem 5
        String letter2 = "Dear harry,\n\t This Java Cource is Nice.\n\t Thanks!";
        System.out.println(letter2);
    }
}