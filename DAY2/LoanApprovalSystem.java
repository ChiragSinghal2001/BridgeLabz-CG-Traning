import java.util.Scanner;

class LoanApprovalSystem{
    public static void main(String[] args){
        Scanner scanner=new Scanner(System.in);

        System.out.print("Enter Credit Score: ");
        int creditScore=scanner.nextInt();
        System.out.print("Annual Income: ");
        double income=scanner.nextDouble();
        System.out.print("Monthly Debt: ");
        double monthlyDebt=scanner.nextDouble();

        String decision;

        if (creditScore < 600) {
            decision = "Rejected";
        } else if (creditScore >= 750 && monthlyDebt <= 40.0) {
            decision = "Approved (Prime 9.0%)";
        } else if (creditScore <= 749 && monthlyDebt <= 35.0 && income >= 400000.0) {
            decision = "Approved (Standard 11.5%)";
        } else {
            decision = "Manual Review";
        }

        System.out.println("Loan Decision: " + decision);
        scanner.close();
        
    }
}