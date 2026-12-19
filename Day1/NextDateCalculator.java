import java.util.Scanner;

public class NextDateCalculator{
    public static void main(String[] args){

     Scanner scanner = new Scanner(System.in);
     System.out.println("enter the date in this format(dd-mm-yyyy): ");
     String input=scanner.next();

     scanner.close();

    String[] parts=input.split("-");
    int day=Integer.parseInt(parts[0]);
    int month=Integer.parseInt(parts[1]);
    int year=Integer.parseInt(parts[2]);

    boolean isLeapYear=(year%4==0 && year%100!=0)|| (year%400==0);

    int dayInMonth=0;
    if(month==2){
        dayInMonth=isLeapYear?29:28;
    }else if(month==4 || month==6 || month==9 || month==11){
        dayInMonth=30;
    }
    else {
        dayInMonth=31;
    }

    day++;
    if(day>dayInMonth){
        day=1;
        month++;
        if(month>12){
            month=1;
            year++;
        }
    }
    System.out.println("next day is: "+day+"-"+month+"-"+year);
    }
}