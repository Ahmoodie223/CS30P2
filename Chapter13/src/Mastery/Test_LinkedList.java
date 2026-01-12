
/*
Program: Test_LinkedList
Last Date of this Revision: Jan 09, 2026
Purpose: To demonstrate how to add and remove elements from a LinkedList.
Author: Khaled Abbas
School: CHHS
Course: Computer Programming 30
*/

package Mastery;

import java.util.LinkedList;

public class Test_LinkedList
{
    public static void main(String[] args)
    {
        LinkedList<String> list = new LinkedList<String>();

        // Test case 1: add and remove
        list.add("A");
        list.add("B");
        list.add("C");

        System.out.println("LinkedList after adding A, B, and C:");
        System.out.println(list);

        list.remove("B");

        System.out.println("LinkedList after removing B:");
        System.out.println(list);

        // Test case 2: add another element
        list.add("D");

        System.out.println("LinkedList after adding D:");
        System.out.println(list);
    }
}


