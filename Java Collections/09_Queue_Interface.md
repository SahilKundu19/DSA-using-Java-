# Queue and Deque Interfaces

**Queue** and **Deque** define contracts for **FIFO** (First-In-First-Out) queues, **LIFO** stacks, and double-ended operations. They extend **Collection**.

---

## Reference Image: Queue & Deque (from the Internet)

*FIFO queue and double-ended queue — see: [Oracle Queue API](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/Queue.html) | [Oracle Deque API](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/Deque.html)*

---

## Queue Interface

**Queue** is for holding elements prior to processing. Typically FIFO; some implementations use priority (e.g. **PriorityQueue**).

### Package & Declaration

```java
import java.util.Queue;

Queue<E> queue;
```

### Core Methods

| Method | Throws on failure | Returns special value |
|--------|--------------------|------------------------|
| Insert | `add(e)` | `offer(e)` → false |
| Remove | `remove()` | `poll()` → null |
| Examine | `element()` | `peek()` → null |

**Prefer** `offer`, `poll`, `peek` to avoid exceptions.

### Example (FIFO)

```java
Queue<String> q = new LinkedList<>();
q.offer("A");
q.offer("B");
q.offer("C");
while (!q.isEmpty()) {
    System.out.println(q.poll());  // A, then B, then C
}
```

---

## Deque Interface

**Deque** (Double Ended Queue) extends **Queue** and supports operations at **both ends**. Can be used as a **queue** (FIFO) or **stack** (LIFO).

### Declaration

```java
import java.util.Deque;

Deque<E> deque;
```

### Head vs Tail

| Operation | Head | Tail |
|-----------|------|------|
| Insert | `addFirst(e)` / `offerFirst(e)` | `addLast(e)` / `offerLast(e)` |
| Remove | `removeFirst()` / `pollFirst()` | `removeLast()` / `pollLast()` |
| Examine | `getFirst()` / `peekFirst()` | `getLast()` / `peekLast()` |

### As a Stack (LIFO)

```java
Deque<String> stack = new ArrayDeque<>();
stack.push("A");
stack.push("B");
stack.pop();   // "B"
stack.peek();  // "A"
```

`push` = `addFirst`, `pop` = `removeFirst`, `peek` = `peekFirst`.

### As a Queue (FIFO)

- **Offer at tail**: `offerLast(e)` or `offer(e)`.
- **Poll from head**: `pollFirst()` or `poll()`.

---

## Implementations

| Class | Use Case |
|-------|----------|
| **LinkedList** | Implements both Queue and Deque; less cache-friendly |
| **ArrayDeque** | Preferred for queue/stack; resizable array, no nulls |
| **PriorityQueue** | Queue only; elements ordered by priority (heap) |

---

## Summary

- **Queue**: FIFO (or priority); use `offer`/`poll`/`peek`.
- **Deque**: both ends; use as queue or stack; **ArrayDeque** is the default implementation.

See **[10_PriorityQueue.md](10_PriorityQueue.md)** and **[11_ArrayDeque.md](11_ArrayDeque.md)** for implementations.

---

## Diagram: Queue (FIFO) vs Deque (Both Ends)

```
Queue (FIFO):
  offer(e) →  [A][B][C]  → poll() returns A first
  head (front)     tail (rear)

Deque (both ends):
  offerFirst → [C][B][A][D][E][F] ← offerLast
  head              tail
  pollFirst ←           → pollLast
```

---

## Example 1: Queue — FIFO with offer/poll/peek

**Explanation**: Queue is for processing elements in FIFO order. offer(e) adds at tail, poll() removes from head, peek() examines head without removing. Prefer offer/poll/peek to avoid exceptions.

### Full Code

```java
import java.util.LinkedList;
import java.util.Queue;

public class QueueFIFODemo {
    public static void main(String[] args) {
        Queue<String> q = new LinkedList<>();
        q.offer("First");
        q.offer("Second");
        q.offer("Third");
        System.out.println("Queue: " + q);
        System.out.println("peek(): " + q.peek());

        System.out.println("Poll order (FIFO):");
        while (!q.isEmpty()) {
            System.out.println("  " + q.poll());
        }
        System.out.println("poll() on empty: " + q.poll());
    }
}
```

### Output

```
Queue: [First, Second, Third]
peek(): First

Poll order (FIFO):
  First
  Second
  Third
poll() on empty: null
```

### Dry Run

| Step | Operation | q (head → tail) | poll/peek return |
|------|-----------|-----------------|-------------------|
| 1–3 | offer("First"), offer("Second"), offer("Third") | [First, Second, Third] | — |
| 4 | peek() | [First, Second, Third] | "First" |
| 5 | poll() | [Second, Third] | "First" |
| 6 | poll() | [Third] | "Second" |
| 7 | poll() | [] | "Third" |
| 8 | poll() | [] | null |

### Complexity (LinkedList / ArrayDeque)

| Operation | Complexity |
|-----------|------------|
| offer(e), poll(), peek() | O(1) |

---

## Example 2: Deque as Stack (LIFO) and as Queue (FIFO)

**Explanation**: Deque supports both ends. As stack: push = addFirst, pop = removeFirst, peek = peekFirst. As queue: offer = offerLast, poll = pollFirst. Same interface, different usage.

### Full Code

```java
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Queue;

public class DequeStackQueueDemo {
    public static void main(String[] args) {
        Deque<String> stack = new ArrayDeque<>();
        stack.push("A");
        stack.push("B");
        stack.push("C");
        System.out.println("As Stack - pop order: " + stack.pop() + ", " + stack.pop() + ", " + stack.pop());

        Queue<String> queue = new ArrayDeque<>();
        queue.offer("X");
        queue.offer("Y");
        queue.offer("Z");
        System.out.println("As Queue - poll order: " + queue.poll() + ", " + queue.poll() + ", " + queue.poll());
    }
}
```

### Output

```
As Stack - pop order: C, B, A
As Queue - poll order: X, Y, Z
```

### Dry Run (Stack)

| Step | stack (top → bottom) | pop() |
|------|------------------------|-------|
| 1–3 | push A,B,C → [C, B, A] | — |
| 4–6 | pop(), pop(), pop() | "C", "B", "A" |

### Dry Run (Queue)

| Step | queue (head → tail) | poll() |
|------|--------------------|--------|
| 1–3 | offer X,Y,Z → [X, Y, Z] | — |
| 4–6 | poll(), poll(), poll() | "X", "Y", "Z" |

### Complexity

| Operation | Complexity |
|-----------|------------|
| push/pop/peek (stack) | O(1) amortized |
| offer/poll/peek (queue) | O(1) amortized |

---

See **[10_PriorityQueue.md](10_PriorityQueue.md)** and **[11_ArrayDeque.md](11_ArrayDeque.md)** for implementations.
