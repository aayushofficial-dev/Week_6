package workshop6;

import java.util.*;

public class question4 {
	public static void main(String[] args) {
		LinkedList<String> colors = new LinkedList<>();
		
		colors.add("Red");
		colors.add("Blue");
		colors.add("Green");
		colors.add("Black");
		colors.add("White");
		
		System.out.println("Original list:");
		for(String color : colors) {
			System.out.println(color);
		}
		
		if(colors.contains("Red")) {
			System.out.println("\nRed exists in the list.");
		}else {
			System.out.println("\nRed doesn't exists in the list.");
		}
		
		Collections.shuffle(colors);
		System.out.println("\nList after shuffle:");
		System.out.println(colors);
		
		Collections.sort(colors);
		System.out.println("\nLinkedList in ascending order:");
		System.out.println(colors);
	}
}
