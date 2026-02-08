# ArrayDeque

**ArrayDeque** is a resizable-array implementation of **Deque**. It supports efficient insertion and removal at **both ends**. No capacity restrictions (grows as needed). **No null elements**.

---

## Declaration & Creation

```java
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Queue;

Deque<String> deque = new ArrayDeque<>();
Queue<Integer> asQueue = new ArrayDeque<>();
ArrayDeque<String> stack = new ArrayDeque<>();
```

---

## Reference Image: ArrayDeque (from the Internet)

*Circular buffer / ring buffer — see: [Oracle ArrayDeque API](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/ArrayDeque.html) | [Circular buffer (Wikipedia)](https://en.wikipedia.org/wiki/Circular_buffer)*

---

## Internal Structure

- **Circular array** (ring buffer).
- Head and tail indices; operations at both ends are O(1) amortized.
- Grows when full (typically 2x); no shrink in standard implementation.

---

## Time Complexity

| Operation | Complexity |
|-----------|------------|
| `addFirst(e)` / `addLast(e)` | O(1) amortized |
| `offerFirst(e)` / `offerLast(e)` | O(1) amortized |
| `removeFirst()` / `removeLast()` | O(1) |
| `pollFirst()` / `pollLast()` | O(1) |
| `getFirst()` / `getLast()` | O(1) |
| `peekFirst()` / `peekLast()` | O(1) |
| `contains(o)` | O(n) |
| `remove(o)` | O(n) |

---

## As a Stack (LIFO)

```java
Deque<String> stack = new ArrayDeque<>();
stack.push("A");
stack.push("B");
stack.push("C");
System.out.println(stack.pop());   // "C"
System.out.println(stack.peek());  // "B"
```

**Prefer ArrayDeque over Stack** for new code.

---

## As a Queue (FIFO)

```java
Queue<String> queue = new ArrayDeque<>();
queue.offer("First");
queue.offer("Second");
queue.offer("Third");
while (!queue.isEmpty()) {
    System.out.println(queue.poll());  // First, Second, Third
}
```

---

## As a Deque (Both Ends)

```java
Deque<Integer> deque = new ArrayDeque<>();
deque.offerFirst(1);
deque.offerLast(2);
deque.offerFirst(0);
deque.offerLast(3);
// Order: 0, 1, 2, 3
System.out.println(deque.pollFirst());  // 0
System.out.println(deque.pollLast());   // 3
```

---

## Null

- **Null** elements are **not** allowed (unlike LinkedList).

---

## When to Use

- **Stack**: LIFO (replace **Stack**).
- **Queue**: FIFO (replace **LinkedList** for simple queues).
- **Deque**: need add/remove at both ends with O(1) and good cache locality.

**ArrayDeque** is usually faster than **LinkedList** for queue and stack usage. See **[09_Queue_Interface.md](09_Queue_Interface.md)** for the Queue/Deque contract.

---

## Diagram: ArrayDeque as Circular Buffer

```
  head=2, tail=5, capacity=8
  Index:  0   1   2   3   4   5   6   7
  Value: [ ] [ ] [C] [D] [E] [ ] [ ] [ ]
              tail-^       head-^
  Logical order: C, D, E (head to tail)
  offerLast(F) → [F] at index 5, tail=6
  pollFirst()   → remove [C], head=3
```

---

## Example 1: ArrayDeque as Stack (LIFO) and as Queue (FIFO)

**Explanation**: ArrayDeque supports O(1) amortized operations at both ends. As stack: push/pop/peek at head. As queue: offer at tail, poll at head. No null elements.

### Full Code

```java
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Queue;

public class ArrayDequeDemo {
    public static void main(String[] args) {
        Deque<String> stack = new ArrayDeque<>();
        stack.push("A");
        stack.push("B");
        stack.push("C");
        System.out.println("Stack peek: " + stack.peek());
        System.out.println("Stack pop order: " + stack.pop() + ", " + stack.pop() + ", " + stack.pop());

        Queue<Integer> queue = new ArrayDeque<>();
        queue.offer(1);
        queue.offer(2);
        queue.offer(3);
        System.out.println("Queue poll order: " + queue.poll() + ", " + queue.poll() + ", " + queue.poll());
    }
}
```

### Output

```
Stack peek: C
Stack pop order: C, B, A
Queue poll order: 1, 2, 3
```

### Dry Run (Stack)

| Step | stack (top → bottom) | peek() | pop() |
|------|------------------------|--------|-------|
| 1–3 | push A,B,C → [C, B, A] | C | — |
| 4–6 | pop(), pop(), pop() | — | C, B, A |

### Dry Run (Queue)

| Step | queue (head → tail) | poll() |
|------|---------------------|--------|
| 1–3 | offer 1,2,3 → [1, 2, 3] | — |
| 4–6 | poll(), poll(), poll() | 1, 2, 3 |

### Complexity

| Operation | Complexity |
|-----------|------------|
| push/pop/peek (stack) | O(1) amortized |
| offer/poll/peek (queue) | O(1) amortized |

---

## Example 2: Deque — Operations at Both Ends

**Explanation**: offerFirst/offerLast add at head/tail; pollFirst/pollLast remove from head/tail. Useful for sliding window or palindrome checks (compare from both ends).

### Full Code

```java
import java.util.ArrayDeque;
import java.util.Deque;

public class ArrayDequeBothEndsDemo {
    public static void main(String[] args) {
        Deque<Integer> deque = new ArrayDeque<>();
        deque.offerFirst(1);
        deque.offerLast(2);
        deque.offerFirst(0);
        deque.offerLast(3);
        System.out.println("Deque: " + deque);

        System.out.println("pollFirst(): " + deque.pollFirst());
        System.out.println("pollLast(): " + deque.pollLast());
        System.out.println("Remaining: " + deque);
    }
}
```

### Output

```
Deque: [0, 1, 2, 3]
pollFirst(): 0
pollLast(): 3
Remaining: [1, 2]
```

### Dry Run

| Step | Operation | deque (first → last) |
|------|-----------|----------------------|
| 1 | offerFirst(1) | [1] |
| 2 | offerLast(2) | [1, 2] |
| 3 | offerFirst(0) | [0, 1, 2] |
| 4 | offerLast(3) | [0, 1, 2, 3] |
| 5 | pollFirst() | [1, 2, 3], returns 0 |
| 6 | pollLast() | [1, 2], returns 3 |

### Complexity

| Operation | Complexity |
|-----------|------------|
| offerFirst/Last, pollFirst/Last, peekFirst/Last | O(1) amortized |

---

**ArrayDeque** is usually faster than **LinkedList** for queue and stack usage. See **[09_Queue_Interface.md](09_Queue_Interface.md)** for the Queue/Deque contract.
