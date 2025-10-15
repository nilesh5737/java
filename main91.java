                          
                          //ArrayList in Java:


/* 
ArrayList in Java: Demo & Methods

- The ArrayList class is the dynamic array found in the java.util package.
- The size of the normal array can not be changed, but ArrayList provides us the 
  ability to increase or decrease the size.
-ArrayList is slower than the standard array, but it helps us to manipulate the data easily.

How to declare an ArrayList :

      ArrayList<Integer> l1 = new ArrayList<>(); /*Creates an ArrayList object of integer type  

Performing various operations on ArrayList :
ArrayList comes with a number of methods that can be used to manipulate the data of the ArrayList.
Let’s take a look at some of the important methods of ArrayList :

1. Adding an element :
     add() method is used to insert an element in the ArrayList.
     add(Object): Inserts an element at the end of the ArrayList.
     add(Index,Object) : Inserts an element at the given index.

2. Removing an Element :
     remove() method is used to delete or remove an element at a given index from the ArrayList.

    Syntax :
           L1.remove(index number);

3. Checking if an ArrayList contains a specific value or not : 
       contains() method is used to check if an ArrayList contains a specified element or not. 
       This method returns the boolean value.
    Syntax :
           l1.contains(element);

4. Merging two ArrayLists :
        The elements of an ArrayList can be merged into another Arraylist with the help of the 
        addAll() method
    Syntax :
          l1.addAll(l2);

5.  Finding the first occurrence of a specified number in the ArrayList :
        Indexof() method prints the index of the first occurrence of a particular number. 
        Returns -1 if the element is not present in the ArrayList.
    Syntax :
         l1.indexOf(element);

        Similarly, you can also find the index of the last occurrence of an element with 
        the help of the lastIndexOf() method.
    Syntax :
         l1.lastIndexOf(element);
         



        
 
*/
import java.util.*;
public class main91 {
    public static void main(String[] args) {
        ArrayList<Integer> l1 = new ArrayList<>();
        ArrayList<Integer> l2 = new ArrayList<>();
         l1.add(45);
         l1.add(43);
         l1.add(87);
         l1.add(29);
         l1.add(10);
         l1.add(0,10);                               // Insert 10 at the 0th index
         l1.set(2,50);

        
         l2.add(23);
         l2.add(43);
         l2.add(93);
         System.out.println("L1 Array list : " + l1);
         System.out.println("L2 Array list : " + l2);
         l1.addAll(l2);                                             // Merging two list 
         System.out.println("Array list After Merging: " + l1);

         

         l1.remove(1);                              //remove the element at the 1st index
         System.out.println("After Removing element : " + l1);

         boolean val = l2.contains(29);
         System.out.println("L2 list contains 29 : " + val);
         System.out.println("L1 list contains 29 : " + l1.contains(29));

         System.out.println("The first occurence of 3 in l1 is at index : " + l1.indexOf(3));
         System.out.println("The first occurence of 3 in l1 is at index : " + l1.indexOf(43));

         System.out.println("The last occurence of 3 in l1 is at index : " + l1.lastIndexOf(43));

         


          

        
    }
}
