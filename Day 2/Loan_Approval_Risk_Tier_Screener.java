import java.util.Scanner;

public class Loan_Approval_Risk_Tier_Screener {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Credit Score: ");
        int creditScore = sc.nextInt();
        System.out.print("Enter Annual Income: ");
        double annualIncome = sc.nextDouble();
        System.out.print("Enter Debt Ratio (%): ");
        double debtRatio = sc.nextDouble();
        String dec;
        if(creditScore <600) {
            dec = "Rejected";
        }
        else if (creditScore >= 750 && debtRatio <= 40) {
            dec = "Approved (Prime 9.0%)";
        }
        else if (creditScore >= 600 && creditScore <= 749
                && debtRatio <= 35 && annualIncome >= 400000) {
            dec = "Approved (Standard 11.5%)";
        }
        else {
            dec = "Manual Review";
        }
        System.out.println("\nLoan Decision: " + dec);
        sc.close();
    }
}