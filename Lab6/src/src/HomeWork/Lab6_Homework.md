# Lab 6: Homework

A university system stores student IDs. All structures initially contain n elements, and each operation is performed individually. The singly linked list keeps a head reference, the doubly linked list keeps head and tail, the stack keeps top, and the queue keeps front and rear.

## A. Operation complexity

"Not supported" means the standard stack or queue does not offer that operation. The value in brackets is the cost if you work on the underlying singly linked list or remove elements to reach it.

| Operation | Singly Linked List | Doubly Linked List | Stack | Queue |
|---|---|---|---|---|
| Insert at beginning | O(1) | O(1) | O(1) (push) | Not supported (O(1)) |
| Insert at end | O(n) | O(1) | Not supported (O(n)) | O(1) (enqueue) |
| Delete from beginning | O(1) | O(1) | O(1) (pop) | O(1) (dequeue) |
| Delete from end | O(n) | O(1) | Not supported (O(n)) | Not supported (O(n)) |
| Access the middle element | O(n) | O(n) | Not supported (O(n)) | Not supported (O(n)) |
| Search for a value | O(n) | O(n) | O(n) | O(n) |
| Peek at first/top element | O(1) | O(1) | O(1) | O(1) |

## B. Scenarios

**Scenario 1: insert and delete at the beginning**

- Choice: a stack implemented with a linked list (a singly linked list used at its head works the same way).
- Both insertion and deletion are O(1).

**Scenario 2: music playlist**

- Choice: a doubly linked list.
- Each node has both next and previous references, so users can move forward and backward. With a tail reference, the last song can be removed without traversing the list.
- Deleting the last element is O(n) in a singly linked list with only a head, because we must find the second-to-last node. It is O(1) in a doubly linked list with a tail.

**Scenario 3: printer requests**

- Choice: a queue, which is First-In, First-Out (FIFO).
- Insertion (enqueue) is O(1) and deletion (dequeue) is O(1).
- A stack is LIFO, so it would print the newest document first. Older documents could wait indefinitely if new ones keep arriving.

## C. Sequence analysis

Starting list: 10 → 20 → 30 → 40 → 50

### a. Complexity of each operation

| Operation | List afterwards / result | Time complexity |
|---|---|---|
| 1. Insert 5 at the beginning | 5 → 10 → 20 → 30 → 40 → 50 | O(1) |
| 2. Insert 60 at the end | 5 → 10 → 20 → 30 → 40 → 50 → 60 | O(n) |
| 3. Delete the node containing 30 | 5 → 10 → 20 → 40 → 50 → 60 | O(n) |
| 4. Search for 40 | Found at the 4th node | O(n) |
| 5. Delete the last node | 5 → 10 → 20 → 40 → 50 | O(n) |
| 6. Access the middle element | 20 | O(n) |

### b. Which operations require traversing the list?

Operations 2, 3, 4, 5 and 6. Only inserting at the beginning does not.

### c. Deleting the last node in a doubly linked list with head and tail

It improves from O(n) to O(1), because tail.prev gives the new last node directly.

### d. With 10,000 elements instead of 5

Inserting at the end, deleting the last node and accessing the middle become much more expensive. Deleting a value and searching also do in the worst case, when the value is near the end or missing. Inserting at the beginning costs the same.
