package edu.handong.csee.java.array.sort;

// Import Arrays for built-in sorting method
import java.util.Arrays;
// Import Scanner for user input
import java.util.Scanner;

public class ArraySorter {

	// Scanner object to read keyboard input
	private Scanner myKeyboard;

	// Array to store numbers entered by the user
	int[] numbers;

	public static void main(String[] args) {

		// Create object of ArraySorter class
		ArraySorter arraySorter = new ArraySorter();

		// Call run() method to start program
		arraySorter.run();
	}

	public void run() {

		// Initialize Scanner
		myKeyboard = new Scanner(System.in);

		// ---- First: Selection Sort ----
		getNumbers();            // Get numbers from user
		runSelectionSort();      // Sort using Selection Sort (manual algorithm)
		printSortingResult();    // Print result

		// ---- Second: Built-in Sort ----
		getNumbers();            // Get numbers again
		runBuiltInSort();        // Sort using Java built-in method
		printSortingResult();    // Print result

		// Close Scanner (good practice)
		myKeyboard.close();
	}

	// Method that uses Java's built-in sorting
	private void runBuiltInSort() {
		Arrays.sort(numbers);
	}

	// Method to print sorted array
	private void printSortingResult() {
		System.out.println("Array values after sorting:");

		for (int i = 0; i < numbers.length; i++) {
			System.out.print(numbers[i] + " ");
		}

		System.out.println();
	}

	// Method to get numbers from user
	public void getNumbers() {

		System.out.print("How many numbers do you want to sort?: ");

		// Read size of array
		int numOfNumbers = myKeyboard.nextInt();

		// Create array with that size
		numbers = new int[numOfNumbers];

		// Read numbers into array
		for (int i = 0; i < numOfNumbers; i++) {
			numbers[i] = myKeyboard.nextInt();
		}

		// Print array before sorting
		System.out.println("Array values before sorting:");
		for (int i = 0; i < numOfNumbers; i++) {
			System.out.print(numbers[i] + " ");
		}

		System.out.println("\n");
	}

	// This method performs Selection Sort manually
	public void runSelectionSort() {


		for (int i = 0; i < numbers.length; i++) {

			// Find index of smallest number from i to end
			int indexOfSmallestNumber = getIndexOfSmallestNumber(i, numbers);

			// Swap if needed
			if (i != indexOfSmallestNumber)
				swap(i, indexOfSmallestNumber, numbers);
		}
	}

	// Swap two numbers in array
	private void swap(int targetIndex, int indexOfSmallestNumber, int[] numbers) {

		int temp = numbers[targetIndex];
		numbers[targetIndex] = numbers[indexOfSmallestNumber];
		numbers[indexOfSmallestNumber] = temp;
	}

	// Find index of smallest number starting from targetIndex
	private int getIndexOfSmallestNumber(int targetIndex, int[] numbers) {

		int smallestIndex = targetIndex;

		// Compare values to find smallest
		for (int i = targetIndex; i < numbers.length - 1; i++) {

			if (numbers[smallestIndex] > numbers[i + 1]) {
				smallestIndex = i + 1;
			}
		}

		return smallestIndex;
	}
}
