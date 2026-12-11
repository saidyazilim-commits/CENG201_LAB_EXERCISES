package Exercise_2;

public class StudentDoublyList {

    private static class Node {
        Student data;
        Node next;
        Node prev;

        Node(Student data) {
            this.data = data;
        }
    }

    private Node head;
    private Node tail;

    public void insertEnd(Student student) {
        Node newNode = new Node(student);
        if (head == null) {
            head = newNode;
        } else {
            tail.next = newNode;
            newNode.prev = tail;
        }
        tail = newNode;
    }

    public Student search(int studentId) {
        Node current = head;
        while (current != null) {
            if (current.data.getStudentId() == studentId) {
                return current.data;
            }
            current = current.next;
        }
        return null;
    }

    public boolean updateGrade(int studentId, int newGrade) {
        Student student = search(studentId);
        if (student != null) {
            student.setGrade(newGrade);
            return true;
        }
        return false;
    }

    public boolean delete(int studentId) {
        Node current = head;
        while (current != null && current.data.getStudentId() != studentId) {
            current = current.next;
        }
        if (current == null) {
            return false;
        }

        if (current == head) {
            head = current.next;
        } else {
            current.prev.next = current.next;
        }

        if (current == tail) {
            tail = current.prev;
        } else {
            current.next.prev = current.prev;
        }
        return true;
    }

    public void displayForward() {
        Node current = head;

        System.out.println("\nStudent Records (Forward):");

        while (current != null) {
            System.out.println(current.data);
            current = current.next;
        }
    }

    public void displayBackward() {
        Node current = tail;

        System.out.println("\nStudent Records (Backward):");

        while (current != null) {
            System.out.println(current.data);
            current = current.prev;
        }
    }

    public void selectionSort() {
        for (Node current = head; current != null; current = current.next) {
            Node min = current;
            for (Node node = current.next; node != null; node = node.next) {
                if (node.data.getGrade() < min.data.getGrade()) {
                    min = node;
                }
            }
            Student temp = current.data;
            current.data = min.data;
            min.data = temp;
        }
    }

    public void insertionSort() {
        if (head == null) {
            return;
        }
        for (Node current = head.next; current != null; current = current.next) {
            Node node = current;
            // Move the student backward while the previous grade is larger.
            while (node.prev != null && node.data.getGrade() < node.prev.data.getGrade()) {
                Student temp = node.data;
                node.data = node.prev.data;
                node.prev.data = temp;
                node = node.prev;
            }
        }
    }
}