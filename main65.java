
                           // Creating package in java

/*
How to create a package in Java :
javac -d . filename.java 

create package
package package_name;

*/

import java.util.Scanner;        // Method 1
//import java.util.*;              // Method 2

public class main65
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        //java.util.Scanner sc = new java.util.Scanner(System.in);    // method 3
        int a = sc.nextInt();
        System.out.println("This is my scanner taking input as : " + a);
    }
} 