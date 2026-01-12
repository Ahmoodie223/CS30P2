package Skillbuilder;

public class LinkedList
{
    private Node head;

    public LinkedList()
    {
        head = null;
    }

    public void addAtFront(String str)
    {
        Node newNode = new Node(str);
        newNode.setNext(head);
        head = newNode;
    }

    public void addAtEnd(String str)
    {
        Node newNode = new Node(str);

        if (head == null)
        {
            head = newNode;
        }
        else
        {
            Node current = head;

            while (current.getNext() != null)
            {
                current = current.getNext();
            }
            current.setNext(newNode);
        }
    }

    public void remove(String str)
    {
        if (head == null)
        {
            return;
        }

        Node current = head;
        Node previous = null;

        while (current != null)
        {
            if (current.getData().equals(str))
            {
                if (previous == null)
                {
                    head = current.getNext();
                }
                else
                {
                    previous.setNext(current.getNext());
                }
                return;
            }

            previous = current;
            current = current.getNext();
        }
    }

    public String toString()
    {
        if (head == null)
        {
            return "There are no items in the list";
        }

        Node current = head;
        String listString = "";

        while (current != null)
        {
            listString = listString + current.getData() + "\n";
            current = current.getNext();
        }

        return listString;
    }

    public int size()
    {
        int count = 0;
        Node current = head;

        while (current != null)
        {
            count += 1;
            current = current.getNext();
        }

        return count;
    }

    public void makeEmpty()
    {
        head = null;
    }
}
