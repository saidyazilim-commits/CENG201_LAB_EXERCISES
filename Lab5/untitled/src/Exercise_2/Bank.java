package Exercise_2;

/**
 * Your Name:        Muhammed Said Genç
 * Your Student ID:  240446015
 * Your Date:        01.12.2026
 * The Bank class manages three tellers and one waiting queue.

 We will use a String array to represent the three teller positions:
 - tellers[0] represents Teller 1.
 - tellers[1] represents Teller 2.
 - tellers[2] represents Teller 3.
 - null means that the teller is available.
 */

public class Bank {

    private String[] tellers;
    private Queue waitingQueue;

    public Bank() {

        // Step 1: Create a String array with 3 elements for tellers.
        tellers = new String[3];
        // Step 2: Initialize all teller positions as null.
        tellers[0] = null;
        tellers[1] = null;
        tellers[2] = null;
        // Step 3: Create a waiting Queue object.
        waitingQueue = new Queue();
    }

    public void arrive(String customerName) {

        // Step 1: Display the customer's arrival message.
        System.out.println("Customer " + customerName + " arrived.");

        // Step 2 & 3: Search for an available teller and assign if found.
        for (int i = 0; i < tellers.length; i++) {
            if (tellers[i] == null) {
                tellers[i] = customerName;
                System.out.println(customerName + " is assigned to Teller " + (i + 1) + ".");
                return;
            }
        }

        // Step 4: Otherwise, all tellers are busy -> add customer to waitingQueue.
        System.out.println("All tellers are busy.");
        waitingQueue.enqueue(customerName);
        System.out.println(customerName + " joins the waiting queue.");
    }

    public void completeTransaction(int tellerNumber) {

        // Step 1: Check whether tellerNumber is between 1 and 3.
        if (tellerNumber < 1 || tellerNumber > 3) {
            System.out.println("Invalid teller number!");
            return;
        }

        int index = tellerNumber - 1;

        // Step 2: Check whether the teller is already available.
        if (tellers[index] == null) {
            System.out.println("Teller " + tellerNumber + " is already available.");
            return;
        }

        // Step 3: Display the completed customer's name.
        System.out.println("Teller " + tellerNumber + " completed " + tellers[index] + "'s transaction.");

        // Step 4: Set the selected teller position to null.
        tellers[index] = null;

        // Step 5: Call assignNextCustomer(tellerNumber) for that teller.
        assignNextCustomer(tellerNumber);
    }

    public void assignNextCustomer(int tellerNumber) {

        // Step 1: Check whether there are customers waiting.
        if (waitingQueue.isEmpty()) {
            System.out.println("No one is waiting!");
            return;
        }

        // Step 2: Remove next customer from queue and assign to the teller.
        String nextCustomer = waitingQueue.dequeue();
        tellers[tellerNumber - 1] = nextCustomer;
        System.out.println(nextCustomer + " is assigned to Teller " + tellerNumber + ".");
    }

    public void displayStatus() {

        System.out.println("\n---------- BANK STATUS ----------");

        // Display the status of all tellers.
        for (int i = 0; i < tellers.length; i++) {

            System.out.print("Teller " + (i + 1) + ": ");

            if (tellers[i] == null) {
                System.out.println("Available");
            } else {
                System.out.println(tellers[i]);
            }
        }

        // Display the waiting queue.
        System.out.print("Waiting Queue: ");
        waitingQueue.display();

        System.out.println("---------------------------------");
    }
}
