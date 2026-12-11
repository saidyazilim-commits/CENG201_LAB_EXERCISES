package Exercise_2;

public class Main {

    public static void main(String[] args) {

        StudentQueue waitingQueue = new StudentQueue();
        StudentDoublyList studentList = new StudentDoublyList();

        // TODO 1: Create five Student objects.
        Student[] students = {
                new Student(24444001, "Ali", 0),
                new Student(24444002, "Ayse", 0),
                new Student(24444003, "Mehmet", 0),
                new Student(24444004, "Zeynep", 0),
                new Student(24444005, "Can", 0)
        };

        // TODO 2 and 3: Insert into the list and the queue.
        for (Student s : students) {
            studentList.insertEnd(s);
            waitingQueue.enqueue(s);
        }

        // TODO 4: Display the initial waiting queue.
        waitingQueue.display();

        // TODO 5: Grade the first three students.
        System.out.println("\n--- Grading Assignments ---");
        int[] grades = {80, 95, 65};
        for (int grade : grades) {
            Student s = waitingQueue.dequeue();
            studentList.updateGrade(s.getStudentId(), grade);
            System.out.println(s.getName() + " graded: " + grade);
        }

        // TODO 6: Display the remaining waiting queue.
        waitingQueue.display();

        // TODO 7: Search for student ID 24444004.
        System.out.println("\n--- Search Student ---");
        Student found = studentList.search(24444004);
        if (found != null) {
            System.out.println("Student found: " + found);
        } else {
            System.out.println("Student not found.");
        }

        // TODO 8: Delete student ID 24444005.
        System.out.println("\n--- Delete Student ---");
        if (studentList.delete(24444005)) {
            System.out.println("Student 24444005 deleted successfully.");
        } else {
            System.out.println("Student not found.");
        }

        // TODO 9: Display all student records.
        studentList.displayForward();

        // Keep an unsorted copy so Insertion Sort has real work to do.
        StudentDoublyList secondList = new StudentDoublyList();
        for (int i = 0; i < 4; i++) {
            secondList.insertEnd(students[i]);
        }

        // TODO 10: Sort and display.
        System.out.println("\n--- Selection Sort Result ---");
        studentList.selectionSort();
        studentList.displayForward();

        System.out.println("\n--- Insertion Sort Result ---");
        secondList.insertionSort();
        secondList.displayForward();
    }
}