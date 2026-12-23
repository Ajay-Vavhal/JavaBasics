package JavaCollection.Array;

import java.util.Arrays;

public class ArrayDemo {

	public static void main(String[] args) {
		// initialization
		//int[] numbers = new int[3];
		int numbers [] = new int[3];

		// Insertion data
		numbers[0] = 1;
		numbers[1] = 2;
		numbers[2] = 3;

		System.out.println(numbers); // prints the object reference
		System.out.println(Arrays.toString(numbers)); // prints the Array

		// Retrieve data
		System.out.println(numbers[1]);

		// Array Size
		System.out.println(numbers.length);
	}
}
