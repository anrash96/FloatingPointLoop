// Anita rashidian
// Assignment 4: Floating Point Loop
// CSC 320

import java.util.Scanner;

public class FloatingPointLoop {
	public static void main(String[] args) {
		Scanner scnr = new Scanner(System.in);

		final int NUM_VALUES = 5; // how many values to read
		final int MAX_ATTEMPTS = 10; // limit to stop an endless loop
		final double INTEREST_RATE = 0.20;

		int count = 0; // number of valid values entered
		int attempts = 0; // number of tries, valid or not
		double total = 0.0;
		double maximum = 0.0;
		double minimum = 0.0;

		System.out.println("Enter " + NUM_VALUES + " floating-point values.");

		//keep reading until 5 values are entered or the try limit is reached
		while (count < NUM_VALUES && attempts < MAX_ATTEMPTS) {
			attempts++;
			System.out.print("Enter value " + (count + 1) + ": ");

			if (scnr.hasNextDouble()) {
				double value = scnr.nextDouble();
				total = total + value;

				//first value is both max and min so far
				if (count == 0 || value > maximum) {
					maximum = value;
				}
				if (count == 0 || value < minimum) {
					minimum = value;
				}
				count ++;
			}
			else {
				//skip bad input so loop can ask again
				System.out.println("Invalid input. Please enter a number.");
				scnr.next();
			}
		}

		//only show results if all 5 values were entered
		if (count == NUM_VALUES) {
			double average = total / NUM_VALUES;
			double interest = total * INTEREST_RATE;

			System.out.println();
			System.out.printf("Total: %.2f%n", total);
			System.out.printf("Average: %.2f%n", average);
			System.out.printf("Maximum: %.2f%n", maximum);
			System.out.printf("Minimum: %.2f%n", minimum);
			System.out.printf("Interest on total at 20%%: %.2f%n", interest);
		}
		else {
			System.out.println("Too many invalid entries. Program ended.");
		}

		scnr.close();

	}

}
