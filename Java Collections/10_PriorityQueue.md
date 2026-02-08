# PriorityQueue

**PriorityQueue** is a **heap-based** implementation of **Queue**. Elements are processed in **priority order** (smallest first by default), not insertion order. No null elements.

---

## Declaration & Creation

```java
import java.util.PriorityQueue;
import java.util.Queue;
import java.util.Comparator;

Queue<Integer> minHeap = new PriorityQueue<>();           // natural order (min-heap)
Queue<String> maxHeap = new PriorityQueue<>(Comparator.reverseOrder());
Queue<Task> byPriority = new PriorityQueue<>(Comparator.comparingInt(Task::getPriority));
PriorityQueue<Integer> withCapacity = new PriorityQueue<>(100);
```

---

## Reference Image: PriorityQueue (from the Internet)

*Binary heap structure — see diagram on: [Oracle PriorityQueue API](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/PriorityQueue.html) | [Binary heap (Wikimedia)](https://commons.wikimedia.org/wiki/File:Binary_heap.svg)*

![Binary min-heap (conceptual)](https://upload.wikimedia.org/wikipedia/commons/thumb/3/38/Max-Heap.svg/300px-Max-Heap.svg.png)

*Above: Binary heap (max-heap example; PriorityQueue is min-heap by default). Source: [Wikimedia Commons – Max-Heap](https://commons.wikimedia.org/wiki/File:Max-Heap.svg), CC BY-SA 3.0.*

---

## Internal Structure

- **Binary min-heap** (by default): smallest element at the root.
- **Poll** returns the smallest element; **peek** returns it without removing.
- Order among elements with equal priority is **not** guaranteed.

---

## Time Complexity

| Operation | Complexity |
|-----------|------------|
| `offer(e)` | O(log n) |
| `poll()` | O(log n) |
| `peek()` | O(1) |
| `remove(o)` | O(n) |
| `contains(o)` | O(n) |

---

## Ordering

- **Natural order**: elements must implement **Comparable** (e.g. Integer, String).
- **Custom order**: pass a **Comparator** (e.g. reverse order, or by a field).

```java
// Min-heap (default): smallest first
PriorityQueue<Integer> min = new PriorityQueue<>();
min.offer(30);
min.offer(10);
min.offer(20);
System.out.println(min.poll());  // 10
System.out.println(min.poll());  // 20
System.out.println(min.poll());  // 30

// Max-heap: largest first
PriorityQueue<Integer> max = new PriorityQueue<>(Comparator.reverseOrder());
max.offer(10);
max.offer(30);
max.offer(20);
System.out.println(max.poll());  // 30
```

---

## Common Operations

```java
PriorityQueue<String> pq = new PriorityQueue<>();
pq.offer("Banana");
pq.offer("Apple");
pq.offer("Cherry");
String first = pq.peek();   // "Apple" (smallest)
String removed = pq.poll(); // "Apple"
int size = pq.size();
pq.clear();
```

---

## Null

- **Null** elements are **not** allowed.

---

## When to Use

- **Scheduling**: process items by priority (e.g. task queue, event simulation).
- **Top-K**: keep K smallest (min-heap) or K largest (max-heap).
- **Merge K sorted** lists/streams (heap of heads).

For FIFO or LIFO without priority, use **ArrayDeque** or **LinkedList**. See **[11_ArrayDeque.md](11_ArrayDeque.md)**.

---

## Diagram: Min-Heap (Binary Heap) — Conceptual

```
         [10]        ← root = minimum (poll returns this)
        /    \
     [20]    [30]
     /  \    /
   [40] [50] [60]

Array representation: [10, 20, 30, 40, 50, 60]
Index 0 = min; children of i at 2i+1, 2i+2
```

---

## Example 1: Min-Heap (Natural Order) and Max-Heap (Reverse Order)

**Explanation**: PriorityQueue is a min-heap by default: peek/poll return the smallest element. With Comparator.reverseOrder() it becomes a max-heap: peek/poll return the largest. offer O(log n), poll O(log n), peek O(1).

### Full Code

```java
import java.util.Comparator;
import java.util.PriorityQueue;
import java.util.Queue;

public class PriorityQueueDemo {
    public static void main(String[] args) {
        Queue<Integer> minHeap = new PriorityQueue<>();
        minHeap.offer(30);
        minHeap.offer(10);
        minHeap.offer(20);
        System.out.println("Min-heap poll order: " + minHeap.poll() + ", " + minHeap.poll() + ", " + minHeap.poll());

        Queue<Integer> maxHeap = new PriorityQueue<>(Comparator.reverseOrder());
        maxHeap.offer(10);
        maxHeap.offer(30);
        maxHeap.offer(20);
        System.out.println("Max-heap poll order: " + maxHeap.poll() + ", " + maxHeap.poll() + ", " + maxHeap.poll());
    }
}
```

### Output

```
Min-heap poll order: 10, 20, 30
Max-heap poll order: 30, 20, 10
```

### Dry Run (Min-Heap)

| Step | Operation | Heap (logical min at root) | poll() |
|------|-----------|-----------------------------|--------|
| 1 | offer(30) | [30] | — |
| 2 | offer(10) | [10, 30] | — |
| 3 | offer(20) | [10, 30, 20] | — |
| 4 | poll() | [20, 30] | 10 |
| 5 | poll() | [30] | 20 |
| 6 | poll() | [] | 30 |

### Dry Run (Max-Heap)

| Step | Operation | Heap (logical max at root) | poll() |
|------|-----------|-----------------------------|--------|
| 1–3 | offer(10), offer(30), offer(20) | [30, 10, 20] (or similar) | — |
| 4–6 | poll(), poll(), poll() | — | 30, 20, 10 |

### Complexity

| Operation | Complexity |
|-----------|------------|
| offer(e) | O(log n) |
| poll() | O(log n) |
| peek() | O(1) |

---

## Example 2: Top-K Smallest Using Min-Heap

**Explanation**: To find K smallest elements: keep a max-heap of size K. For each new element, if it is smaller than the heap's max, remove max and add the new element. Finally, the heap contains the K smallest. Here we use a min-heap and poll K times from a heap filled with all elements (simpler but uses O(n) space).

Alternative (space O(K)): use a max-heap of size K and only add when size < K or when new value < peek().

### Full Code

```java
import java.util.Comparator;
import java.util.PriorityQueue;
import java.util.Queue;

public class PriorityQueueTopKDemo {
    public static void main(String[] args) {
        int[] arr = {40, 10, 30, 20, 50};
        int k = 3;
        Queue<Integer> minHeap = new PriorityQueue<>();
        for (int x : arr) minHeap.offer(x);
        System.out.print("Top " + k + " smallest: ");
        for (int i = 0; i < k; i++) {
            System.out.print(minHeap.poll() + " ");
        }
    }
}
```

### Output

```
Top 3 smallest: 10 20 30
```

### Dry Run

| Step | minHeap (after offers) | poll() × 3 |
|------|-------------------------|------------|
| 1 | [10, 20, 30, 40, 50] (min at root) | — |
| 2 | poll 10 → [20, 40, 30, 50]; poll 20 → [30, 40, 50]; poll 30 → [40, 50] | 10, 20, 30 |

### Complexity

| Operation | Complexity |
|-----------|------------|
| Build heap (n offers) | O(n log n) |
| K polls | O(K log n) |
| Total | O(n log n) for n elements |

---

For FIFO or LIFO without priority, use **ArrayDeque** or **LinkedList**. See **[11_ArrayDeque.md](11_ArrayDeque.md)**.
