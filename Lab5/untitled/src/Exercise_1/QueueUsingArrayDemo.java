package Exercise_1;

/**
 * Your Name:        Muhammed Said Genç
 * Your Student ID:  240446015
 * Your Date:        01.12.2026
 */
public class QueueUsingArrayDemo {

    public static void main(String[] args) {

        String[] students = {
                "Ali", "Ayse", "Mehmet", "Zeynep", "Ahmet",
                "Elif", "Mustafa", "Fatma", "Can", "Ece",
                "Burak", "Deniz", "Emre", "Selin", "Mert",
                "Ceren", "Kerem", "Dilan", "Onur", "Seda"
        };

        // TODO: Create your Queue object with capacity 10.
        Queue<String> queue = new Queue<>(10);

        // TODO: Insert the first 10 student names into the queue.
        // Use a for loop.
        for (int i = 0; i < 10; i++) {
            queue.enqueue(students[i]);
        }

        // TODO: Display the original queue.
        System.out.println("Original Queue: " + queue.toString());

        // TODO: Display the queue size.
        System.out.println("Queue size: " + queue.size());

        // TODO: Display the first student using peek().
        System.out.println("First Student: " + queue.peek());

        // TODO: Remove three students using dequeue().
        // Display the name of each removed student.
        System.out.println("Removing three students: ");
        for (int i = 0; i < 3; i++) {
            System.out.println("Removed: " + queue.dequeue());
        }

        // TODO: Display the remaining queue.
        System.out.println("Queue After Removal: " + queue.toString());

        // TODO: Display the final queue size.
        System.out.println("Final Queue Size: " + queue.size());

        // QUESTION: if I want to add the student[11], (because I have dequeue 3 student so there is empty parts in the array)
        // Try the code bellow and give an answer to: why does it give an error? and what can you use to add the 11 student to the array?
        queue.enqueue(students[11]);
        System.out.println("Queue After Adding students[11]: " + queue.toString());
        System.out.println("Queue Size: " + queue.size());
        /*
         * Answer: Because we use a circular queue with count tracking, after dequeuing 3 elements
         * (count becomes 7 < 10), there is space available and enqueue(students[11]) succeeds.
         * It only blocks insertion when count == capacity (10 elements currently in the queue).
         * To support unbounded or growing capacity beyond 10 concurrent elements, we can use a
         * resizable/dynamic array or a linked-list-based queue implementation.
         */
    }
}
