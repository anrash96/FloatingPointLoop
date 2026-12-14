import java.util.Scanner;

public class TaxWithholding {
	public static void main(String[] args) {
		Scanner scnr = new Scanner(System.in);
		
		//Ask for weekly income
		System.out.print("Enter your weekly income (0 to quit): $");
		double weeklyIncome = scnr.nextDouble();
		
		//Keep going until the user enters 0 to quit
		while (weeklyIncome > 0) {
			//Choose tax rate based on income bracket
			double taxRate;
			if (weeklyIncome < 500) {
				taxRate = 0.10;
			}
			else if (weeklyIncome < 1500) {
				taxRate = 0.15;
			}
			else if (weeklyIncome < 2500) {
				taxRate = 0.20;
			}
			else {
				taxRate = 0.30;
			}
			
			//Calculate the weekly withholding amount
			double withholding = weeklyIncome * taxRate;
			
			// Display the results, rounded to 2 decimal places
			System.out.printf("Weekly income: $%.2f%n", weeklyIncome);
			System.out.printf("Tax rate: %.0f%%%n", taxRate * 100);
			System.out.printf("Weekly withholding: $%.2f%n", withholding);
			System.out.println();
			
			//Ask for the next income amount
			System.out.print("Enter your weekly income (0 to quit): $");
			weeklyIncome = scnr.nextDouble();
		}
		
		System.out.println("Goodbye!");
		scnr.close();
	}
}