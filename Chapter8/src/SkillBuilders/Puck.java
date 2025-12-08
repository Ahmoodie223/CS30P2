package SkillBuilders;

public class Puck extends Disk implements Comparable<Puck>
{

    private double weight;
    private boolean standard;
    private boolean youth;

    public Puck(double weight) 
    {
        super(1.5, 1);  
        this.weight = weight;

        if (weight >= 5.0 && weight <= 5.5) 
        {
            standard = true;
            youth = false;
        }
        else if (weight >= 4.0 && weight <= 4.5) 
        {
            youth = true;
            standard = false;
        }
        else 
        {
            standard = false;
            youth = false;
        }
    }

    public double getWeight() 
    {
        return weight;
    }

    public String getDivision() 
    {
        if (standard)
        {
            return "Standard";
        }
        else if (youth)
        {
            return "Youth";
        }
        else
        {
            return "Invalid puck weight";
        }
    }

    public boolean equals(Object obj) 
    {
        Puck testObj = (Puck)obj;

        return (testObj.getWeight() == weight &&
                testObj.getDivision().equals(this.getDivision()) &&
                testObj.getThickness() == this.getThickness() &&
                testObj.getRadius() == this.getRadius());
    }

    public String toString() 
    {
        return "Puck weight: " + weight + " oz, Division: " + getDivision();
    }

    @Override
    public int compareTo(Puck p)
    {
        if (getWeight() < p.getWeight())
        {
            return -1;
        }
        else if (getWeight() > p.getWeight())
        {
            return 1;
        }
        else
        {
            return 0;
        }
    }
}
