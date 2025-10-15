/* 
HashSet in Java
- HashSet class uses a hash table for storing the elements.
- It implements the set interface.
- Duplicate values are not allowed.
- Before storing any object, the hashset uses the hashCode() and equals() method to check any 
  duplicate entry in the hash table.
- Allows null value.
- Best suited for search operations.

-> Constructors Of HashSet :
  1. HashSet(): This constructor is used to create a new empty HashSet that can store 
     16 elements and have a load factor of 0.75.
  2. HashSet(int initialCapacity): This constructor is used to create a new empty HashSet which 
     has the capacity to store the specified number of elements and having a load factor of 0.75.
  3. HashSet(int initialCapacity, float loadFactor): This constructor is used to create a new
     empty HashSet with the capacity & load factor equal to specified integer and float value.
  4. HashSet(Collection<? extends E> c): This constructor is used to create a HashSet using the 
     elements of collection c.
 
*/

import java.util.HashSet;

public class main95
{
    public static void main(String[] args) {
        HashSet<Integer> hash = new HashSet<>();
        hash.add(12);
        hash.add(11);
        hash.add(15);
        hash.add(11);                            //Duplicate values are not allowed.
        hash.add(20);
        hash.add(22);
        

        System.out.println("The Hash table is : " + hash);
        hash.remove(12);                             //deletes 12 from the hashset
        System.out.println("myHashSet after removing a element : " + hash);

        System.out.println(hash.isEmpty());

        hash.clear();
        System.out.println(hash.isEmpty());
         
        

    }
}