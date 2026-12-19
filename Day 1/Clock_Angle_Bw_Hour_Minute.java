import java.util.Scanner;

public class Clock_Angle_Bw_Hour_Minute {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Hour: ");
        int hour = sc.nextInt();
        System.out.print("Enter Minute: ");
        int minute = sc.nextInt();

        double hourAngle = (hour % 12) * 30 + minute * 0.5;
        double minuteAngle = minute * 6;
        double angle = Math.abs(hourAngle - minuteAngle);

        if (angle > 180) {
            angle = 360 - angle;
        }

        System.out.printf(
            "Smaller Hand Angle at %d:%02d -> %.1f degrees%n",
            hour, minute, angle
        );
    }
}