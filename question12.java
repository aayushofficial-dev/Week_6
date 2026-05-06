package workshop6;

import java.util.Arrays;
import java.util.Collections;

public class question12 {
	public static void main(String[] args) {
		Integer[] numbers = {4, 6, 9, 3, 1};
		
		Arrays.sort(numbers);
		System.out.println("Ascending order: ");
		System.out.println(Arrays.toString(numbers));
		
		Arrays.sort(numbers, Collections.reverseOrder());
		System.out.println("\nDescending order: ");
		System.out.println(Arrays.toString(numbers));
	}
}
