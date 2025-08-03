package TaxWithholdingCalculator;
import java.util.Scanner;

public class TaxWithholdingCalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Prompt the user for weekly income
        System.out.print("Enter weekly income: ");
        double income = scanner.nextDouble();

        double taxRate;

        // Determine the applicable tax rate
        if (income < 500) {
            taxRate = 0.10;
        } else if (income >= 500 && income < 1500) {
            taxRate = 0.15;
        } else if (income >= 1500 && income < 2500) {
            taxRate = 0.20;
        } else {
            taxRate = 0.30;
        }

        // Calculate tax withheld
        double taxWithheld = income * taxRate;

        // Display results
        System.out.printf("Income: $%.2f%n", income);
        System.out.printf("Tax Rate: %.0f%%%n", taxRate * 100);
        System.out.printf("Tax Withheld: $%.2f%n", taxWithheld);

        scanner.close();
    }
}