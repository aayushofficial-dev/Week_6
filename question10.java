package workshop6;

import java.util.*;

public class question10 {
	public static void main(String[] args) {
		HashMap<String, String> contacts = new HashMap<>();
		
		contacts.put("Aayush", "9700501736");
		contacts.put("Riwaj", "9821078900");
		contacts.put("Ronash", "9805078999");
		contacts.put("Ronak", "9807050899");
		
		System.out.println("Contact list:");
		
		for(Map.Entry<String, String> entry : contacts.entrySet()) {
			System.out.println("Name: " + entry.getKey() +
					", Phone number: " + entry.getValue());
		}
	}
}
