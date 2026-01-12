package Skillbuilder;

public class LinkedListTester
{
    public static void main(String[] args)
    {
        LinkedList list = new LinkedList();

        list.addAtFront("314");
        list.addAtFront("Cherry");
        list.addAtFront("Apple");

        System.out.println("List has " + list.size() + " items.");
        System.out.println(list);
    }
}
