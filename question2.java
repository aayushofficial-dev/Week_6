package workshop6;

import java.util.LinkedList;

public class question2 {
	public static void main(String[] args) {
		LinkedList<String> list = new LinkedList<>();
		
		if(list.isEmpty()) {
			System.out.println("Linkedlist is empty.");
		}else {
			System.out.println("LinkedList is not empty.");
		}
		
		list.addFirst("Aayush");
		list.addFirst("Ronash");
		
		list.addLast("Ronak");
		list.addLast("Riwaj");
		
		if(list.isEmpty()) {
			System.out.println("LinkedList is empty");
		}else {
			System.out.println("\nLinkedList isn't empty now.");
		}
		
		System.out.println("\nFinal LinkedList:");
		System.out.println(list);
	}
}
