# LinkedList

**LinkedList** is a doubly linked list implementation of **List** and **Deque**. Each node holds an element and references to the previous and next nodes.

---

## Declaration & Creation

```java
import java.util.LinkedList;
import java.util.List;
import java.util.Deque;

List<String> asList = new LinkedList<>();
Deque<Integer> asDeque = new LinkedList<>();
LinkedList<Double> concrete = new LinkedList<>();
```

---

## Reference Image: LinkedList (from the Internet)

*Doubly linked list structure — see diagram on: [Oracle LinkedList API](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/LinkedList.html) | [W3Schools – Java LinkedList](https://www.w3schools.com/java/java_linkedlist.asp) | [Open Data Structures – DLList](https://opendatastructures.org/ods-java/3_2_DLList_Doubly_Linked_Li.html)*

---

## Internal Structure

- **Doubly linked list**: each node has `prev` and `next` pointers.
- No random access by index in O(1); traversing to index `i` is O(i).
- Adding/removing at **head** or **tail** is O(1) when you have a reference to the node (or use `addFirst`/`addLast`/`removeFirst`/`removeLast`).

---

## Time Complexity

| Operation | Complexity |
|-----------|------------|
| `get(index)` | O(n) |
| `set(index, e)` | O(n) |
| `add(e)` at end | O(1) |
| `add(index, e)` | O(n) to reach index |
| `addFirst(e)` / `addLast(e)` | O(1) |
| `removeFirst()` / `removeLast()` | O(1) |
| `remove(index)` | O(n) |

---

## List vs Deque Operations

As a **List**:

```java
LinkedList<String> list = new LinkedList<>();
list.add("A");
list.add("B");
list.get(1);      // "B" — traverses list
list.add(1, "X"); // insert at index 1
```

As a **Deque** (queue / stack):

```java
list.addFirst("First");
list.addLast("Last");
String first = list.removeFirst();
String last = list.removeLast();
list.peekFirst();
list.peekLast();
```

---

## When to Use

- Frequent **insertions/deletions at beginning or end**.
- Implementing **queues** or **stacks** (though **ArrayDeque** is often faster for that).
- When you need **List + Deque** in one type.

When you only need queue/stack behavior, **ArrayDeque** is usually a better choice than LinkedList. See **[11_ArrayDeque.md](11_ArrayDeque.md)**.

---

## Diagram: Doubly Linked List Structure

```
head                                                    tail
  |                                                       |
  v                                                       v
[Node] <--> [Node] <--> [Node] <--> [Node] <--> [Node]
  "A"         "B"         "C"         "D"         "E"
  prev=null   prev        prev        prev        prev
  next        next        next        next    next=null

addFirst("X") → new node at head, O(1)
addLast("Y")  → new node at tail, O(1)
get(2)        → traverse 2 steps from head, O(n)
```

---

## Example 1: LinkedList as List — Index Access is O(n)

**Explanation**: get(i) and add(i, e) require traversing from head to index i, so they are O(n). add(e) at end and addFirst/addLast are O(1).

### Full Code

```java
import java.util.LinkedList;
import java.util.List;

public class LinkedListListDemo {
    public static void main(String[] args) {
        List<String> list = new LinkedList<>();
        list.add("First");
        list.add("Second");
        list.add("Third");
        System.out.println("List: " + list);

        String at1 = list.get(1);
        System.out.println("get(1): " + at1);

        list.add(1, "Inserted");
        System.out.println("After add(1, \"Inserted\"): " + list);

        list.addFirst("Head");
        list.addLast("Tail");
        System.out.println("After addFirst/addLast: " + list);

        String removed = list.remove(2);
        System.out.println("After remove(2), removed: " + removed + ", list: " + list);
    }
}
```

### Output

```
List: [First, Second, Third]
get(1): Second
After add(1, "Inserted"): [First, Inserted, Second, Third]
After addFirst/addLast: [Head, First, Inserted, Second, Third, Tail]
After remove(2), removed: Inserted, list: [Head, First, Second, Third, Tail]
```

### Dry Run

| Step | Operation | list (logical) | Notes |
|------|-----------|----------------|--------|
| 1–3 | add("First"), add("Second"), add("Third") | [First, Second, Third] | O(1) each at tail |
| 4 | get(1) | — | Traverse: head→First→Second; return "Second" (O(n)) |
| 5 | add(1, "Inserted") | [First, Inserted, Second, Third] | Traverse to index 1, link new node (O(n)) |
| 6–7 | addFirst("Head"), addLast("Tail") | [Head, ..., Tail] | O(1) each |
| 8 | remove(2) | [Head, First, Second, Third, Tail] | Traverse to index 2, unlink (O(n)); removed "Inserted" |

### Complexity

| Operation | Complexity | Reason |
|-----------|------------|--------|
| add(e) / addLast(e) | O(1) | Tail pointer |
| addFirst(e) | O(1) | Head pointer |
| add(i, e) | O(n) | Traverse to index i |
| get(i) | O(n) | Traverse to index i |
| removeFirst() / removeLast() | O(1) | Head/tail update |

---

## Example 2: LinkedList as Queue (FIFO) and as Stack (LIFO)

**Explanation**: As a queue: offer at tail, poll from head (FIFO). As a stack: push at head, pop from head (LIFO). Both head/tail operations are O(1).

### Full Code

```java
import java.util.LinkedList;
import java.util.Queue;
import java.util.Deque;

public class LinkedListQueueStackDemo {
    public static void main(String[] args) {
        // FIFO Queue: offer at tail, poll from head
        Queue<String> queue = new LinkedList<>();
        queue.offer("Job1");
        queue.offer("Job2");
        queue.offer("Job3");
        System.out.println("Queue (FIFO) poll order:");
        while (!queue.isEmpty()) {
            System.out.println("  " + queue.poll());
        }

        // LIFO Stack: push at head, pop from head
        Deque<String> stack = new LinkedList<>();
        stack.push("A");
        stack.push("B");
        stack.push("C");
        System.out.println("Stack (LIFO) pop order:");
        while (!stack.isEmpty()) {
            System.out.println("  " + stack.pop());
        }
    }
}
```

### Output

```
Queue (FIFO) poll order:
  Job1
  Job2
  Job3

Stack (LIFO) pop order:
  C
  B
  A
```

### Dry Run (Queue)

| Step | Operation | queue (head → tail) |
|------|-----------|----------------------|
| 1 | offer("Job1") | [Job1] |
| 2 | offer("Job2") | [Job1, Job2] |
| 3 | offer("Job3") | [Job1, Job2, Job3] |
| 4 | poll() | [Job2, Job3], returns "Job1" |
| 5 | poll() | [Job3], returns "Job2" |
| 6 | poll() | [], returns "Job3" |

### Dry Run (Stack)

| Step | Operation | stack (top → bottom) |
|------|-----------|------------------------|
| 1 | push("A") | [A] |
| 2 | push("B") | [B, A] |
| 3 | push("C") | [C, B, A] |
| 4 | pop() | [B, A], returns "C" |
| 5 | pop() | [A], returns "B" |
| 6 | pop() | [], returns "A" |

### Diagram: Queue vs Stack

```
Queue (FIFO):
  offer → [Job1] → [Job2] → [Job3] → poll
  head                              tail

Stack (LIFO):
  push → [C] → [B] → [A]  (top)
  pop ← [C] first, then [B], then [A]
```

---

When you only need queue/stack behavior, **ArrayDeque** is usually a better choice than LinkedList. See **[11_ArrayDeque.md](11_ArrayDeque.md)**.
