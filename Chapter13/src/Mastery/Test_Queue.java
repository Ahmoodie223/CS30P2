/*
Program: Test_Queue
Last Date of this Revision: Jan 09, 2026
Purpose: To demonstrate how to add and remove elements from a Queue using LinkedList.
Author: Khaled Abbas
School: CHHS
Course: Computer Programming 30
*/

package Mastery;

import java.util.Queue;
import java.util.LinkedList;

public class Test_Queue
{
    public static void main(String[] args)
    {
        Queue<String> queue = new LinkedList<String>();

        // Test case 1: add and remove
        queue.add("A");
        queue.add("B");

        System.out.println("Queue after adding A and B:");
        System.out.println(queue);

        String removedItem = queue.remove();

        System.out.println("Removed item: " + removedItem);
        System.out.println("Queue after removing:");
        System.out.println(queue);

        // Test case 2: add another item
        queue.add("C");

        System.out.println("Queue after adding C:");
        System.out.println(queue);
    }
}