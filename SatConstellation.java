import java.util.ArrayList;
import java.util.Scanner;
import java.io.File;

public class SatConstellation
{
    private String satConstellationName;
    private Country country;
    private ArrayList<Satellite> satelliteList;

    public SatConstellation()
    {
        setSatConstellationName("unknown");
        country = new Country();
        satelliteList = new ArrayList<Satellite>();
    }

    public SatConstellation(String constellationName, String countryName)
    {
        setSatConstellationName(constellationName);
        country = new Country(countryName);
        satelliteList = new ArrayList<Satellite>();
        createSatellites();
    }

    public String getSatConstellationName()
    {
        return satConstellationName;
    }

    public void setSatConstellationName(String name)
    {
        this.satConstellationName = name;
    }

    public void createSatellites()
    {
        Scanner keyboard = new Scanner(System.in);
        System.out.printf("Enter name of file to read list from: \n");
        String fileName = keyboard.nextLine();
        
        File file = new File(fileName);
        if(!file.exists())
        {
            System.out.printf("File %s not found\n", fileName);
            return;
        }
        
        try
        {
            Scanner fileScanner = new Scanner(file);
            while (fileScanner.hasNextLine())
            {
                String satelliteName = fileScanner.nextLine().trim();
                if (!satelliteName.isEmpty())
                {
                    Satellite satellite = new Satellite(satelliteName);
                    satelliteList.add(satellite);
                }
            }
            fileScanner.close();
        }
        catch (Exception e)
        {
            System.out.printf("Error reading file %s\n", fileName);
        }
    }

    public int getNumSatellites()
    {
        return satelliteList.size();
    }

    public Satellite getSatellite(int index)
    {
        if (index < 0 || index >= satelliteList.size())
        {
            System.out.printf("Satellite does not exist\n");
            return null;
        }
        return satelliteList.get(index);
    }

    public String toString()
    {
        StringBuilder result = new StringBuilder();
        result.append("The name of ").append(country.getCountryName()).append("'s satellite constellation is ").append(satConstellationName).append("\n");

        for (int i = 0; i < satelliteList.size(); i++)
        {
            result.append(satelliteList.get(i).toString()).append("\n");
        }
        return result.toString();
    }
}