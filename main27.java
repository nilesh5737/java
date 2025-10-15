
                             // for_each_loop

/*
   For each loop is an enhanced version of for loop.
   - It travels each element of the data structure one by one.
   - Note that you can not skip any element in for loop and it is also not possible
     to traverse elements in reverse order with the help of for each loop.
   - It increases the readability of the code.
   - If you just want to simply traverse an array from start to end then it is recommended 
     to use for each loop.

Syntax :
   for (int element:Arr) 
   {
     System.out.println(element);       //Prints all the elements
   } 
*/

public class main27
{
    public static void main(String[] args)
    {
        //int marks[]={23,46,78,65,43,12};
        //float marks[]={23.86,46.00,78,65.3,43.4,12.09};

          String students[]= {"Nilesh","Atharv","Nikhil","Prathamesh"};
          System.out.println("The size of array is : " + students.length);

          System.out.println("Elements of array in reverse order are : ");
          for(int i=students.length-1; i>=0; i--)
          {
            System.out.println(students[i]);
          }



          //Display the all element in array by using "for_each_loop" 
          System.out.println("By Using for_each_loop");
          for(String element: students)
          {
            System.out.println(element);
          }



    }

}