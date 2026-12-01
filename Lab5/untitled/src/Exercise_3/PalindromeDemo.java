package Exercise_3;

/**
 * PalindromeDemo.java
 *
 * Your Name:        Muhammed Said Genç
 * Your Student ID:  240446015
 * Your Date:        01.12.2026
 */

import java.util.Scanner;

public class PalindromeDemo {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Step 1: Ask the user to enter a string.
        System.out.print("Enter a string: ");
        String text = input.nextLine();

        // Step 2: Create a Stack and a Queue.
        // Use the length of the input string as capacity.
        Stack s = new Stack(text.length());
        Queue q = new Queue(text.length());

        // Step 3: Traverse the string from left to right.
        for (int i = 0; i < text.length(); i++) {
            // Get the character at the current index.
            char c = text.charAt(i);
            // Insert the character into the stack.
            s.push(c);
            // Insert the same character into the queue.
            q.enqueue(c);
        }

        // Step 4: Assume the string is a palindrome.
        boolean isPalindrome = true;

        // Step 5: Compare characters while the queue is not empty.
        while (!q.isEmpty()) {

            // Remove one character from the stack (LIFO -> reversed order).
            char c1 = s.pop();

            // Remove one character from the queue (FIFO -> original order).
            char c2 = q.dequeue();

            // Compare the two characters.
            // If they are different, update isPalindrome.
            // Stop comparing if a mismatch is found.
            if (c1 != c2) {
                isPalindrome = false;
                break;
            }
        }

        // Step 6: Display whether the string is a palindrome.
        if (isPalindrome) {
            System.out.println("\"" + text + "\"" + " is a palindrome.");
        } else {
            System.out.println("\"" + text + "\"" + " is not a palindrome.");
        }

        System.out.println("---------------------------------");
        input.close();
    }
}
