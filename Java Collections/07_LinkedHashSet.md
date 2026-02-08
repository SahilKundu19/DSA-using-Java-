# LinkedHashSet

**LinkedHashSet** extends **HashSet** and maintains a **doubly linked list** across entries. Iteration order is **insertion order** — the order in which elements were first added.

---

## Declaration & Creation

```java
import java.util.LinkedHashSet;
import java.util.Set;

Set<String> set = new LinkedHashSet<>();
LinkedHashSet<Integer> nums = new LinkedHashSet<>();
LinkedHashSet<String> withCapacity = new LinkedHashSet<>(100);
```

---

## Reference Image: LinkedHashSet (from the Internet)

*Hash table + linked list for insertion order — see: [Oracle LinkedHashSet API](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/LinkedHashSet.html)*

---

## Internal Structure

- **Hash table** for O(1) add/remove/contains (like HashSet).
- **Linked list** running through entries to preserve insertion order.
- Slightly more memory than HashSet due to the links.

---

## Time Complexity

| Operation | Complexity |
|-----------|------------|
| `add(e)` | O(1) |
| `remove(o)` | O(1) |
| `contains(o)` | O(1) |
| Iteration | O(n), in insertion order |

---

## Key Difference from HashSet

| | HashSet | LinkedHashSet |
|---|---------|----------------|
| Order | Unordered | **Insertion order** |
| Iteration | Unpredictable | Predictable (insertion order) |
| Performance | Slightly faster | Slightly more overhead |

---

---

## Diagram: LinkedHashSet — Hash Table + Linked List

```
Hash buckets:     [ ] [Banana] [ ] [Apple] [ ] [Cherry] ...
                       |          |           |
Insertion list:   head → Banana → Apple → Cherry → null (tail)
                  (iteration follows this order)
```

---

## Example 1: Insertion Order Preserved

**Explanation**: LinkedHashSet combines HashSet's O(1) lookup with a linked list that records insertion order. Iteration always follows the order in which elements were first added.

### Full Code

```java
import java.util.LinkedHashSet;
import java.util.Set;

public class LinkedHashSetDemo {
    public static void main(String[] args) {
        Set<String> set = new LinkedHashSet<>();
        set.add("Banana");
        set.add("Apple");
        set.add("Cherry");
        set.add("Apple");
        System.out.println("LinkedHashSet (insertion order): " + set);

        set.remove("Apple");
        set.add("Date");
        System.out.println("After remove Apple, add Date: " + set);
    }
}
```

### Output

```
LinkedHashSet (insertion order): [Banana, Apple, Cherry]
After remove Apple, add Date: [Banana, Cherry, Date]
```

### Dry Run

| Step | Operation | set (insertion order) |
|------|-----------|------------------------|
| 1 | add("Banana") | [Banana] |
| 2 | add("Apple") | [Banana, Apple] |
| 3 | add("Cherry") | [Banana, Apple, Cherry] |
| 4 | add("Apple") | [Banana, Apple, Cherry] (duplicate ignored) |
| 5 | remove("Apple") | [Banana, Cherry] |
| 6 | add("Date") | [Banana, Cherry, Date] |

### Complexity

| Operation | Complexity |
|-----------|------------|
| add/remove/contains | O(1) |
| Iteration | O(n), in insertion order |

---

## Example 2: First-Seen Order (Deduplicate While Preserving Order)

**Explanation**: Given a stream of items, we want unique elements in the order they first appeared. LinkedHashSet does this in one pass: add each item; duplicates are ignored; iteration gives first-seen order.

### Full Code

```java
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

public class LinkedHashSetFirstSeenDemo {
    public static void main(String[] args) {
        List<String> stream = Arrays.asList("C", "A", "B", "A", "C", "D", "B");
        Set<String> firstSeen = new LinkedHashSet<>(stream);
        System.out.println("First-seen order (unique): " + firstSeen);
    }
}
```

### Output

```
First-seen order (unique): [C, A, B, D]
```

### Dry Run

| Step | Element | firstSeen (insertion order) |
|------|---------|-----------------------------|
| 1 | "C" | [C] |
| 2 | "A" | [C, A] |
| 3 | "B" | [C, A, B] |
| 4 | "A" | [C, A, B] (duplicate) |
| 5 | "C" | [C, A, B] (duplicate) |
| 6 | "D" | [C, A, B, D] |
| 7 | "B" | [C, A, B, D] (duplicate) |

### Complexity

| Operation | Complexity |
|-----------|------------|
| Building set from n elements | O(n) |

---

## When to Use

- Need **unique elements** with **predictable iteration order** (insertion order).
- Building ordered sets without sorting (e.g. "first seen" order).

For **sorted** order, use **TreeSet**. See **[08_TreeSet.md](08_TreeSet.md)**.
