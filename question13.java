package workshop6;

import java.util.*;

public class question13 {
	public static void main(String[] args) {
		ArrayList<String> colors = new ArrayList<>();
		
		colors.add("Red");
		colors.add("Blue");
		colors.add("Green");
		colors.add("White");
		colors.add("Black");
		colors.add("Yellow");
		colors.add("Orange");
		
		System.out.println("Original List: ");
		System.out.println(colors);
		
		Collections.sort(colors);
		System.out.println("\nSorted in Ascending order: ");
		System.out.println(colors);
		
		Collections.sort(colors, Collections.reverseOrder());
		System.out.println("\nSorted in Descending order: ");
		System.out.println(colors);
	}
}
