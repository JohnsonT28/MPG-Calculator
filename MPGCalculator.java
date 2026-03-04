import java.util.Scanner;

public class MPGCalculator {
    public static void main(String[] args) {
        Scanner scnr= new Scanner(System.in);
        //Variables
        double previousMiles;
        double currentMiles;
        double fuelTankSize;
        double fuelPumped;
        double milesPerGallon;
        double tripMiles;
        double fullTankMileage;
        //User Input
        System.out.println("This program will help you understand how many MPG you get!");
        System.out.print("Input your vehicles previous miles on the odometer : ");
        previousMiles = scnr.nextDouble();
        System.out.print("Input your vehicles current miles on the odometer : ");
        currentMiles = scnr.nextDouble();
        System.out.print("Input the vehicles fuel tank size (in gallons) : ");
        fuelTankSize = scnr.nextDouble();
        System.out.print("Input the amount of fuel pumped (in gallons) : ");
        fuelPumped = scnr.nextDouble();
        System.out.println();
        System.out.println("Calculating .....");
        //Calculations
        tripMiles = currentMiles - previousMiles;
        milesPerGallon = tripMiles / fuelPumped;
        fullTankMileage = fuelTankSize * milesPerGallon;
        //Output
        System.out.println();
        System.out.println("Your drove " + tripMiles + " miles between fuel stops!");
        System.out.printf("Your previous MPG was %.2f MPG\n", milesPerGallon);
        System.out.printf("You may get up to %.2f Miles on a full tank of fuel!\n", fullTankMileage);







    }
}
