/*

LinkedList in Java: Demo & Methods
- The LinkedList class in Java provides us with the doubly linked list data structure.
- Each element of the linked list is known as a node.
- Each node points to the address of the next node & its previous node.
 

Linked lists are preferred over the Array list because the insertion & deletion in the linked lists 
can be done in a constant time. But, in arrays, if we want to add or delete an element in between then, 
we need to shift all the other elements.
In a linked list, it is impossible to directly access an element because we need to traverse the whole 
linked list to get the desired element.

-> ArrayList Vs. LinkedList :
  - Although ArrayList & LinkedList both implement the List interface and have the same methods,
    it is important to understand when to use which one.
  - The insertion & deletion can be done in constant time in Linked List, so it is best to use the linked 
    list when you need to add or remove elements frequently.
  - Use ArrayList when you want to access the random elements frequently, as it can’t be done 
    in a linked list in constant time.

Performing various operations on LinkedList :


1. Inserting an element at the start of the linked list:
       addFirst() method is used to insert an element at the start of the linked list.
    
2. Inserting an element at the last of the linked list:
       addlast() method is used to insert an element at the start of the linked list.
*/
import java.util.*;
public class main92 {
    public static void main(String[] args) {
        LinkedList<Integer> l1 = new LinkedList<>();
        LinkedList<Integer> l2 = new LinkedList<>();
        l2.add(15);
        l2.add(18);
        l2.add(19);

        l1.add(6);
        l1.add(7);
        l1.add(4);
        l1.add(6);
        l1.add(0, 5);
        l1.add(0, 1);
        l1.addAll(0, l2);
        l1.addLast(676);                                     // addLast() method 
        l1.addFirst(788);                                     // addFirst() method
        System.out.println(l1.contains(27));
        System.out.println(l1.indexOf(6));
        System.out.println(l1.lastIndexOf(6));
        //l1.clear();
        l1.set(1, 566);
        for(int i=0; i<l1.size(); i++){
            System.out.print(l1.get(i));
            System.out.print(", ");
        }
    }
    
}
