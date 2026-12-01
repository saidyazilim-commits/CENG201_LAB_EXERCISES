package Exercise_2;

/**
 * Exercise_2.Node.java
 * Your Name:        Muhammed Said Genç
 * Your Student ID:  240446015
 * Your Date:        _
 */

public class Node {

    String customerName;
    Node next;

    public Node(String customerName) {

        // Step 1: Store the customer's name.
        this.customerName = customerName;
        // Step 2: Initialize the next pointer as null.
        this.next = null;
    }
}

