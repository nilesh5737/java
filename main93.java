                          // ArrayDequeue

/*
-> ArrayDeque in Java
   - ArrayDeque = Resizable array + Deque interface.
   - ArrayDeque implements the Queue & Deque interface.
   - There are no capacity restrictions for ArrayDeque, and it provides us the facility 
     to add or remove any element from both sides of the queue.
   - Also known as Array Double Ended Queue.
   - It is faster than Linked list and stack.

Constructors of ArrayDeque class :
 1. ArrayDeque(): Used to create an empty array deque that has the capacity to hold 16 elements.
 2. ArrayDeque(int numElements): Used to create an empty array deque that has the capacity to 
    hold the specified number of elements.
 3. ArrayDeque(Collection<? extends E> c): Used to create an array deque containing all the 
    elements of the specified collections.
 */

import java.util.ArrayDeque;

public class main93 {
    public static void main(String[] args) {
        ArrayDeque<Integer> a1 = new ArrayDeque<>();
        a1.add(99);
        a1.add(18);
        a1.add(76);
        a1.addFirst(23);
        a1.offerFirst(12);
        a1.addLast(73);
        a1.offerLast(12);

        System.out.println("The ArrayDeque is : " + a1);
        System.out.println("The First element in ArrayDeque : " + a1.getFirst());
        System.out.println("The First element in ArrayDeque : " + a1.getLast());

        a1.removeLast();
        a1.removeFirst();

        System.out.println("The After Deletion last and first element in ArrayDeque is : " + a1);

        
    }
}
