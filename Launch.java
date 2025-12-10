import java.util.Scanner;

public class Launch
{
    public static void main(String[] args)
    {
        Scanner keyboard = new Scanner(System.in);
        
        System.out.printf("Please enter the name of the Country: ");
        String countryName = keyboard.nextLine();
        
        System.out.printf("Please enter the name of the Satellite Constellation: ");
        String constellationName = keyboard.nextLine();
        
        SatConstellation constellation = new SatConstellation(constellationName, countryName);
        
        System.out.println(constellation.toString());
        
        int numSatellites = constellation.getNumSatellites();
        
        if (numSatellites > 1)
        {
            Satellite firstSatellite = constellation.getSatellite(0);
            boolean foundMatch = false;
            
            for (int i = 1; i < numSatellites; i++)
            {
                Satellite currentSatellite = constellation.getSatellite(i);
                if (currentSatellite.equals(firstSatellite))
                {
                    System.out.println(currentSatellite.toString());
                    foundMatch = true;
                }
            }
            
            if (!foundMatch)
            {
                System.out.println("There is no satellite that matches the first satellite");
            }
            
            Satellite lastSatellite = constellation.getSatellite(numSatellites - 1);
            lastSatellite.setSatelliteName(firstSatellite.getSatelliteName());
            lastSatellite.setSatelliteOrbitHeight(firstSatellite.getSatelliteOrbitHeight());
            
            if (lastSatellite.equals(firstSatellite))
            {
                System.out.printf("The satellite named %s has a maximum orbital height of %d miles and equals the first satellite in the ArrayList\n", lastSatellite.getSatelliteName(), lastSatellite.getSatelliteOrbitHeight());
            }
        }
        else
        {
            System.out.println("There are no satellites to compare");
        }
        
        keyboard.close();
    }
}