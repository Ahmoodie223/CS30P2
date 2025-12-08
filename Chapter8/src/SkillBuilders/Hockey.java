package SkillBuilders;

public class Hockey {

    public static void main(String[] args) {

        Puck p1 = new Puck(5.2);
        Puck p2 = new Puck(4.3);
        Puck p3 = new Puck(6.0);
        Puck p4 = new Puck(5.1);  // added so compareTo(p4) works

        System.out.println(p1);
        System.out.println(p2);
        System.out.println(p3);

        // Puck Part 2
        System.out.println("Puck 1 compared to Puck 2: " + p1.compareTo(p2));
        System.out.println("Puck 2 compared to Puck 1: " + p2.compareTo(p1));
        System.out.println("Puck 2 compared to Puck 4: " + p2.compareTo(p4));
        System.out.println("Puck 2 compared to Puck 2: " + p2.compareTo(p2));
    }

}
