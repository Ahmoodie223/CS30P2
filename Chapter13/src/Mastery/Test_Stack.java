/*
Program: Test_Stack
Last Date of this Revision: Jan 12, 2026
Purpose: To demonstrate how to push and pop elements using a Stack.
Author: Khaled Abbas
School: CHHS
Course: Computer Programming 30
*/

package Mastery;

import java.util.Stack;

public class Test_Stack
{
    public static void main(String[] args)
    {
        Stack<String> stack = new Stack<String>();

        // Test case 1: push and pop
        stack.push("A");
        stack.push("B");

        System.out.println("Stack after pushing A and B:");
        System.out.println(stack);

        String removedItem = stack.pop();

        System.out.println("Popped item: " + removedItem);
        System.out.println("Stack after popping:");
        System.out.println(stack);

        // Test case 2: push another element
        stack.push("C");

        System.out.println("Stack after pushing C:");
        System.out.println(stack);
    }
}
