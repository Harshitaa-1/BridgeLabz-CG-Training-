import java.util.Scanner;

public class Seasonal_Energy_Mode_Selector {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Season (S/W): ");
        char season = sc.next().charAt(0);
        System.out.print("Enter Room Temperature: ");
        double temp = sc.nextDouble();

        String mode;
        String seasonName;
        double targetTemp = 0;

        if (season == 'S' || season == 's') {
            seasonName = "Summer";
            if (temp > 28) {
                mode = "High Cool";
                targetTemp = 22;
            }
            else if (temp >= 23 && temp <= 28) {
                mode = "Eco Cool";
                targetTemp = 25;
            }
            else {
                mode = "Fan Only";
                targetTemp = temp;
            }
        }
        else if (season == 'W' || season == 'w') {
            seasonName = "Winter";
            if (temp < 16) {
                mode = "High Heat";
                targetTemp = 24;
            }
            else if (temp >= 16 && temp <= 22) {
                mode = "Eco Heat";
                targetTemp = 20;
            }
            else {
                mode = "Fan Only";
                targetTemp = temp;
            }
        }
        else {
            System.out.println("Invalid Season");
            return;
        }
        System.out.println("Season: " + seasonName +
                " | Temp: " + temp +
                " C -> Mode: " + mode);
        System.out.println("Recommended Target Temperature: " +
                targetTemp + " C");
    }
}