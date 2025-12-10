import java.util.Random;

public class Satellite
{
    private static Random randy = new Random(4);
    private String satelliteName;
    private int satelliteOrbitHeight;

    public Satellite()
    {
        setSatelliteName("unknown");
        setSatelliteOrbitHeight();
    }

    public Satellite(String name)
    {
        setSatelliteName(name);
        setSatelliteOrbitHeight();
    }

    public String getSatelliteName()
    {
        return satelliteName;
    }

    public int getSatelliteOrbitHeight()
    {
        return satelliteOrbitHeight;
    }

    public void setSatelliteName(String name)
    {
        this.satelliteName = name;
    }

    public void setSatelliteOrbitHeight()
    {
        this.satelliteOrbitHeight = randy.nextInt(211) + 160;
    }

    public void setSatelliteOrbitHeight(int height)
    {
        this.satelliteOrbitHeight = height;
    }

    public String toString()
    {
        return "The satellite named " + satelliteName + " has a maximum orbital height of " + satelliteOrbitHeight + " miles";
    }

    public boolean equals(Object obj)
    {
        if (this == obj) return true;
        if (obj == null || this.getClass() != obj.getClass()) return false;

        Satellite other = (Satellite) obj;
        return satelliteName.equals(other.satelliteName) && satelliteOrbitHeight == other.satelliteOrbitHeight;
    }
}