package workshop6;

import java.util.ArrayDeque;

public class question7 {
	public static void main(String[] args) {
		ArrayDeque<String> queue = new ArrayDeque<>();
		
		queue.offer("Document1");
		queue.offer("Document2");
		queue.offer("Document3");
		
		System.out.println("After adding Document1, Document2, Document3: ");
		System.out.println(queue);
		
		String removed = queue.poll();
		System.out.println("\nDequeued Job: " + removed);
		
		queue.offer("Document4");
		queue.offer("Document5");
		
		System.out.println("\nAfter adding Document4 and Document5: ");
		System.out.println(queue);
		
		String next = queue.peek();
		System.out.println("\nNext Job (Peek): " + next);
		
		System.out.println("\nFinal Queue: ");
		System.out.println(queue);
	}
}
