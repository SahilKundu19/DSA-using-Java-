# Vector and Stack

**Vector** and **Stack** are legacy classes in the Java Collections Framework. They are **thread-safe** but generally superseded by **ArrayList** and **ArrayDeque** for new code.

---

## Reference Image: Vector & Stack (from the Internet)

*Structure and LIFO — see: [Oracle Vector API](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/Vector.html) | [Oracle Stack API](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/Stack.html)*

---

## Vector

**Vector** is a growable array similar to ArrayList but **synchronized** (thread-safe). Methods like `add`, `get`, `remove` are synchronized.

### Declaration

```java
import java.util.Vector;

Vector<String> vec = new Vector<>();
Vector<Integer> withCapacity = new Vector<>(100);
Vector<Double> withCapacityAndIncrement = new Vector<>(50, 10);
```

### Characteristics

- **Thread-safe**: safe for use from multiple threads (with a performance cost).
- **Growth**: can specify initial capacity and capacity increment.
- **Legacy methods**: `elementAt(i)`, `addElement(e)`, `removeElementAt(i)`, etc. Prefer List methods: `get(i)`, `add(e)`, `remove(i)`.

### When to Use

- Rarely. For thread-safe lists, prefer:
  - `Collections.synchronizedList(new ArrayList<>())`, or
  - `CopyOnWriteArrayList` from `java.util.concurrent` for read-heavy workloads.

---

## Stack

**Stack** extends **Vector** and provides **LIFO** (Last-In-First-Out) operations: `push`, `pop`, `peek`.

### Declaration

```java
import java.util.Stack;

Stack<String> stack = new Stack<>();
stack.push("A");
stack.push("B");
String top = stack.peek();  // "B"
String popped = stack.pop(); // "B"
boolean empty = stack.isEmpty();
```

### Key Methods

| Method | Description |
|--------|-------------|
| `push(E e)` | Push element onto top |
| `pop()` | Remove and return top |
| `peek()` | Return top without removing |
| `empty()` | true if stack is empty |
| `search(Object o)` | 1-based distance from top, or -1 |

### Why Not Use Stack?

- **Stack** is built on **Vector**, so it carries synchronization overhead.
- **ArrayDeque** is the recommended replacement for a stack: use `push`/`pop`/`peek` on **Deque**.

```java
Deque<String> stack = new ArrayDeque<>();
stack.push("A");
stack.push("B");
stack.pop();   // "B"
stack.peek(); // "A"
```

---

## Summary

| Class | Prefer Instead |
|-------|----------------|
| Vector | ArrayList (or synchronized list / concurrent collections) |
| Stack | ArrayDeque (as a stack) |

See **[11_ArrayDeque.md](11_ArrayDeque.md)** for the modern stack/queue implementation.

---

## Example 1: Vector — Synchronized List (Legacy)

**Explanation**: Vector behaves like ArrayList but methods are synchronized. We show basic add/get and the legacy method `elementAt`. Prefer ArrayList for new code.

### Full Code

```java
import java.util.Vector;

public class VectorDemo {
    public static void main(String[] args) {
        Vector<String> vec = new Vector<>();
        vec.add("One");
        vec.add("Two");
        vec.add("Three");
        System.out.println("Vector: " + vec);
        System.out.println("get(1): " + vec.get(1));
        System.out.println("elementAt(2) (legacy): " + vec.elementAt(2));

        Vector<Integer> withCapacity = new Vector<>(5);
        for (int i = 1; i <= 3; i++) withCapacity.add(i * 10);
        System.out.println("With initial capacity 5: " + withCapacity + ", size=" + withCapacity.size());
    }
}
```

### Output

```
Vector: [One, Two, Three]
get(1): Two
elementAt(2) (legacy): Three
With initial capacity 5: [10, 20, 30], size=3
```

### Dry Run

| Step | Operation | vec |
|------|-----------|-----|
| 1–3 | add("One"), add("Two"), add("Three") | [One, Two, Three] |
| 4 | get(1) | returns "Two" |
| 5 | elementAt(2) | returns "Three" (same as get(2)) |

### Complexity

| Operation | Complexity | Same as ArrayList |
|-----------|------------|--------------------|
| add(e), get(i), set(i,e) | O(1) amortized / O(1) | Yes, but with sync overhead |

---

## Example 2: Stack — LIFO with push/pop/peek (Legacy)

**Explanation**: Stack extends Vector; push adds at end, pop removes from end (LIFO). We trace push/pop/peek and show search (1-based from top). Prefer ArrayDeque for new code.

### Full Code

```java
import java.util.Stack;

public class StackDemo {
    public static void main(String[] args) {
        Stack<String> stack = new Stack<>();
        stack.push("A");
        stack.push("B");
        stack.push("C");
        System.out.println("Stack: " + stack);
        System.out.println("peek(): " + stack.peek());
        System.out.println("search(\"B\"): " + stack.search("B"));  // 1-based from top

        System.out.println("Pop order (LIFO):");
        while (!stack.empty()) {
            System.out.println("  pop() -> " + stack.pop());
        }
    }
}
```

### Output

```
Stack: [A, B, C]
peek(): C
search("B"): 2

Pop order (LIFO):
  pop() -> C
  pop() -> B
  pop() -> A
```

### Dry Run

| Step | Operation | stack (bottom → top) | peek() | search("B") |
|------|-----------|------------------------|--------|-------------|
| 1 | push("A") | [A] | — | — |
| 2 | push("B") | [A, B] | — | — |
| 3 | push("C") | [A, B, C] | — | — |
| 4 | peek() | [A, B, C] | C | — |
| 5 | search("B") | — | — | 2 (B is 2nd from top) |
| 6 | pop() | [A, B] | — | returns C |
| 7 | pop() | [A] | — | returns B |
| 8 | pop() | [] | — | returns A |

### Diagram: Stack LIFO

```
push("A")  push("B")  push("C")
   |          |          |
   v          v          v
  [A]   →   [A]   →   [A]
            [B]       [B]   ← top (peek/pop)
                      [C]

pop() → remove [C], then [B], then [A]
```

### Complexity

| Operation | Complexity |
|-----------|------------|
| push(e) | O(1) amortized |
| pop() | O(1) |
| peek() | O(1) |
| search(o) | O(n) |

---

See **[11_ArrayDeque.md](11_ArrayDeque.md)** for the modern stack/queue implementation.
