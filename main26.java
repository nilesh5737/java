
                                     // Array

/*
Introduction to Arrays
  - An array is a collection of similar types of data having contiguous memory allocation.
  - The indexing of the array starts from 0., i.e 1st element will be stored at the 0th index,
    2nd element at 1st index, 3rd at 2nd index, and so on.
  - The size of the array can not be increased at run time therefore we can store only a 
    fixed size of elements in array.
   
1. int[] marks;                       //Declaration!
   marks = new int[5];                //Memory allocation!

2. int[] marks = new int[5];          //Declaration + Memory allocation!

3. int[] marks = {100,70,80,71,98}    // Declare + Initialize!

Note : Array indices start from 0 and go till (n-1) where n is the size of the array.
*/
public class main26
{
    public static void main(String[] args)
    {
        int marks[] = new int[5];
        marks[0]=56;
        marks[1]=57;
        marks[2]=58;
        marks[3]=50;
        marks[4]=90;
        System.out.println(marks[4]);     // Access of element
        System.out.println("Size of array is : " + marks.length);  // length of array

        //Display the element in array
        System.out.print("The elements in array are :");
        for(int i=0; i<marks.length; i++)
        {
            System.out.print(" " + marks[i]);
        }

    }
}



