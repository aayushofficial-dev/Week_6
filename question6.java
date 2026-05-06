package workshop6;

import java.util.Stack;

public class question6 {
    public static void main(String[] args) {

        String sentence = "Hello World";
        
        String[] words = sentence.split(" ");

        Stack<String> stack = new Stack<>();

        for (String word : words) {
            stack.push(word);
        }

        String reversed = "";
        while (!stack.isEmpty()) {
            reversed += stack.pop() + " ";
        }

        System.out.println("Original: " + sentence);
        System.out.println("Reversed: " + reversed.trim());
    }
}