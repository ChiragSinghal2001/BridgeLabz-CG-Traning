import java.util.Scanner;

public class HotelRoomTariff {
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);
        
        System.out.print("Enter Room Type(S/D/U): ");
        char roomType=scanner.next().charAt(0);

        System.out.print("Enter number of nights: ");
        int nights=scanner.nextInt();

        System.out.print("Peak Season(Yes/No): ");
        String peakSeason=scanner.next().toUpperCase();
        

        System.out.print("Weekend Stay(Yes/No): ");
        String weekendStay=scanner.next().toUpperCase();

        System.out.print("Breakfast Included(Yes/No): ");
        String breakfast=scanner.next().toUpperCase();

        scanner.close();
        Double pricePerNight=0.0;
        switch(roomType){
            case 'S':
                pricePerNight=2500.0;
                break;
            case 'D':
                pricePerNight=4000.0;
                break;
            case 'U':
                pricePerNight=7000.0;
                break;
            default:
                System.out.println("Invalid Room Type");
                return;
        }

        if(peakSeason.equals("YES")){
            pricePerNight+=pricePerNight*0.25;
        }

        if(weekendStay.equals("YES")){
            pricePerNight+=500;
        }

        if(breakfast.equals("YES")){
            pricePerNight+=350;
        }

        double totalAmount=pricePerNight*nights;

        System.out.printf("Nightly Rate: Rs%.2f %d-Nights Total: Rs %.2f%n :", pricePerNight,nights,totalAmount);

    }
}