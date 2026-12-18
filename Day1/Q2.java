import java.util.Scanner;

public class FreightTariff {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Zone (N/S/E/W): ");
        char zone = Character.toUpperCase(scanner.next().charAt(0));

        System.out.print("Weight (kg): ");
        double weight = scanner.nextDouble();

        System.out.print("Hazardous (Yes/No): ");
        String hazardous = scanner.next();

        System.out.print("Priority (Yes/No): ");
        String priority = scanner.next();

        double rate = 0.0;
        if (zone == 'N') {
            rate = 12.0;
        } else if (zone == 'S') {
            rate = 15.0;
        } else if (zone == 'E') {
            rate = 18.0;
        } else if (zone == 'W') {
            rate = 14.0;
        } else {
            System.out.println("Invalid zone entered.");
            scanner.close();
            return;
        }
        double zoneBase = weight * rate;
        double heavyFee = (weight > 50) ? zoneBase * 0.10 : 0.0;
        double hazardFee = hazardous.equalsIgnoreCase("Yes") ? 500.0 : 0.0;

        double total = zoneBase + heavyFee + hazardFee;
        if (priority.equalsIgnoreCase("Yes")) {
            total *= 1.25;
        }

        System.out.printf("Zone Base Charge  : Rs %.2f%n", zoneBase);
        System.out.printf("Heavy Fee (10%%)   : Rs %.2f%n", heavyFee);
        System.out.printf("Hazard Escort Fee : Rs %.2f%n", hazardFee);
        System.out.printf("Priority Total    : Rs %.2f%n", total);

        scanner.close();
    }
}