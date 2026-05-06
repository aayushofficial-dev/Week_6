package workshop6;

import java.util.Stack;

public class question5 {
	public static void main(String[] args) {
		Stack<String> tasks = new Stack<>();
		
		tasks.push("Read");
		tasks.push("Write");
		tasks.push("Code");
		
		System.out.println("After pushing Read, Write and Code:");
		System.out.println(tasks);
		
		String removeTask = tasks.pop();
		System.out.println("\nPopped task:" + removeTask);
		
		tasks.push("Debug");
		tasks.push("Test");
		
		System.out.println("\nAfter pushing Debug and Test:");
		System.out.println(tasks);
		
		String topTask = tasks.peek();
		System.out.println("\nTop Task (Peek):" + topTask);
		
		System.out.println("Final Stack:");
		System.out.println(tasks);
	}
}
