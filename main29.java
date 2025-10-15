
                         // Practice set
/*

 1. Create an array of 5 floats and calculate their sum.
 2. Write a program to find out whether a given integer is present in an array or not.
 3. Calculate the average marks from an array containing marks of all students in physics 
    using a for-each loop.
 4. Create a Java program to add two matrices of size 2x3.
 5. Write a Java program to reverse an array.
 6. Write a Java program to find the maximum element in an array.
 7. Write a Java program to find the maximum element in a Java array.
 8. Write a Java program to find whether an array is sorted or not.

*/


import java.util.Scanner;
public class main29
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
 /*       
        // practice problem 1
        float num[] = new float[5];
        num[0] = 4.18f;
        num[1] = 9.22f;
        num[2] = 5.03f;
        num[3] = 8.03f;
        num[4] = 9.14f;
        float sum = 0;
        for(int i=0;i<5;i++)
        {
            sum = sum + num[i];
        }
        System.out.println("The total sum of five float number in array is : " + sum);
*/
/*
         // Practice problem 2
         int num1[] = {34,45,56,67,21};
         System.out.println("Enter a number which is you want search : ");
         int a = sc.nextInt();
         boolean isArray = false;
         for(int element: num1)
         {
            if(element==a)
            {
                isArray = true;
                break;
            }
         }
         if(isArray)
         {
            System.out.println("Yes, Your number is present in array ");
         }
         else
         {
            System.out.println("No, Your number is not present in array ");
         }
*/
/*
        // Practice problem 3
        float num[] =  {45.34f,56.78f,67.09f,45.87f,90.00f};
        float sum = 0;
        for(float element: num)
        {
            sum = sum + element;
        }

        float avg = sum/num.length;
        System.out.println("The Average marks is : " + avg);
*/
/*
     // Practice problem 4
     int mat1[][] = {{2,3,4},
                     {3,6,4}};

     int mat2[][] = {{4,3,4},
                     {4,6,4}};  

     int mat3[][] = {{0,0,0},
                     {0,0,0}};
     for(int i=0;i<mat1.length;i++)   
     {
        for(int j=0;j<mat1[i].length;j++)
        {   
            System.out.printf("Setting value for i=%d and j=%d\n", i,j);
            mat3[i][j] = mat1[i][j] + mat2[i][j];
        } 
     }

      System.out.println("\nThe resultant matrix is : ");
      for(int i=0;i<mat3.length;i++)   
        {
            for(int j=0;j<mat3[i].length;j++)       
              {
                  System.out.print(mat3[i][j] + " ");
              }
            System.out.println(" ");
        }
*/
/*
     // practice problem 5
     float num[] =  {45.09f,56.45f,67.78f,45.00f,90.04f};
     System.out.println("The reversed array is :");
     for(int i=num.length-1; i>=0; i--)
     {
        System.out.print(num[i] + " ");
     }

    // Another Method of reversing array
    float temp;
    int a = Math.floorDiv(num.length,2);
    for(int i=0; i<=a; i++)
    {    
        temp=num[i];
        num[i] = num[(num.length-1-i)];
        num[(num.length-1-i)]= temp;
    }
    System.out.println("\nBy Using another method");
    for(float element: num)
    {
        System.out.print(element + " ");
    }
*/

/*
    // Practice problem 7
    int num1[] = {34,45,5,67,21};
    int max = num1[0];
    for(int i=0; i<num1.length; i++)
    {
       if(max<num1[i])
       {
          max = num1[i];
       }
    }
    System.out.println("The maximum number in array is : " + max);
*/

/*
    // Practice problem 7
    int num1[] = {34,45,5,67,21};
    int min = num1[0];
    for(int i=0; i<num1.length; i++)
    {
       if(min>num1[i])
       {
        min = num1[i];
       }
    }
    System.out.println("The minimum number in array is : " + min);
*/
     
    // Practice Problem 8
    int arr1[] = {7,45,63,73,251};
    boolean isSorted = true;
    for(int i=0; i<arr1.length-1; i++)
    {
        if(arr1[i]>arr1[i+1])
        {
            isSorted = false;
            break;
        }
    }
    if(isSorted)
    {
        System.out.println("Yes, array is sorted");
    }
    else
    {
       System.out.println("No, array is not sorted");
    }

    }
}

