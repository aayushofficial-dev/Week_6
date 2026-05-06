package workshop6;

import java.util.ArrayList;

public class studentList {
	public static void main(String[] args) {
		ArrayList<String> students = new ArrayList<>();
		
		students.add("Aayush");
		students.add("Ronash");
		students.add("Ronak");
		students.add("Riwaj");
		students.add("Darpan");
		
		System.out.println("Original list:");
		System.out.println(students);
		
		students.remove("Aayush");
		
		System.out.println("\nUpdated list after removing:");
		System.out.println(students);
	}
}
