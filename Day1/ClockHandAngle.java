import java.util.Scanner;

public class ClockHandAngle{
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Time (HH:MM): ");
        String input = scanner.next();

        scanner.close();
        
        String[] parts = input.split(":");
        int hour = Integer.parseInt(parts[0]);
        int minute = Integer.parseInt(parts[1]);

        double hourAngle = (hour % 12) * 30.0 + minute * 0.5;
        double minuteAngle = minute * 6.0;

        double angle = Math.abs(hourAngle - minuteAngle);
        if (angle > 180.0) {
            angle = 360.0 - angle;
        }

        System.out.printf("Smaller Hand Angle at %s -> %.1f degrees%n", input, angle);

    }
}