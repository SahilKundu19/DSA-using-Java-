# LinkedHashMap

**LinkedHashMap** extends **HashMap** and maintains a **doubly linked list** across entries. Iteration order can be **insertion order** (default) or **access order** (LRU-style).

---

## Declaration & Creation

```java
import java.util.LinkedHashMap;
import java.util.Map;

Map<String, Integer> map = new LinkedHashMap<>();
LinkedHashMap<Integer, String> concrete = new LinkedHashMap<>();
// Access order (LRU): least recently used first
LinkedHashMap<String, Integer> accessOrder = new LinkedHashMap<>(16, 0.75f, true);
```

---

## Reference Image: LinkedHashMap (from the Internet)

*HashMap + linked list for insertion/access order — see: [Oracle LinkedHashMap API](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/LinkedHashMap.html)*

---

## Internal Structure

- **Hash table** for O(1) get/put/remove (like HashMap).
- **Linked list** through entries to preserve order.
- **Insertion order**: order in which keys were first inserted.
- **Access order** (constructor `(initialCapacity, loadFactor, true)`): order changes on get/put; useful for LRU caches.

---

## Time Complexity

| Operation | Complexity |
|-----------|------------|
| `get(key)` | O(1) |
| `put(key, value)` | O(1) |
| `remove(key)` | O(1) |
| Iteration | O(n), in defined order |

---

## Insertion vs Access Order

```java
// Insertion order (default)
LinkedHashMap<String, Integer> insertOrder = new LinkedHashMap<>();
insertOrder.put("C", 3);
insertOrder.put("A", 1);
insertOrder.put("B", 2);
System.out.println(insertOrder.keySet());  // [C, A, B]

// Access order: get/put moves key to end (most recently used)
LinkedHashMap<String, Integer> accessOrder = new LinkedHashMap<>(16, 0.75f, true);
accessOrder.put("A", 1);
accessOrder.put("B", 2);
accessOrder.put("C", 3);
accessOrder.get("A");  // A moves to end
System.out.println(accessOrder.keySet());  // [B, C, A]
```

---

## Null

- **One null key** allowed (like HashMap).
- **Null values** allowed.

---

## When to Use

- Need **key–value** storage with **predictable iteration order** (insertion or access).
- **LRU cache**: use access-order LinkedHashMap and override `removeEldestEntry` to evict oldest.

For **sorted by key**, use **TreeMap**. See **[15_TreeMap.md](15_TreeMap.md)**.

---

## Diagram: LinkedHashMap — Insertion vs Access Order

```
Insertion order (default):
  put C → put A → put B
  List: C → A → B

Access order (LRU, constructor with true):
  put A, put B, put C  →  List: A → B → C
  get(A)  →  A moves to end  →  List: B → C → A
```

---

## Example 1: Insertion Order — Predictable Iteration

**Explanation**: LinkedHashMap (default) maintains insertion order of keys. Iteration over keySet() or entrySet() follows the order in which keys were first inserted. get/put/remove remain O(1).

### Full Code

```java
import java.util.LinkedHashMap;
import java.util.Map;

public class LinkedHashMapInsertOrderDemo {
    public static void main(String[] args) {
        Map<String, Integer> map = new LinkedHashMap<>();
        map.put("Charlie", 3);
        map.put("Alice", 1);
        map.put("Bob", 2);
        System.out.println("Insertion order: " + map);
        System.out.println("keySet(): " + map.keySet());
    }
}
```

### Output

```
Insertion order: {Charlie=3, Alice=1, Bob=2}
keySet(): [Charlie, Alice, Bob]
```

### Dry Run

| Step | Operation | map (insertion order) |
|------|-----------|------------------------|
| 1 | put("Charlie", 3) | {Charlie=3} |
| 2 | put("Alice", 1) | {Charlie=3, Alice=1} |
| 3 | put("Bob", 2) | {Charlie=3, Alice=1, Bob=2} |

### Complexity

| Operation | Complexity |
|-----------|------------|
| put, get, remove | O(1) |
| Iteration | O(n), insertion order |

---

## Example 2: Access Order (LRU-Style) — get Moves Key to End

**Explanation**: LinkedHashMap(16, 0.75f, true) uses **access order**: get(key) and put(key, v) move that key to the end (most recently used). Iteration order is least-recently-used first. Useful for LRU caches.

### Full Code

```java
import java.util.LinkedHashMap;
import java.util.Map;

public class LinkedHashMapAccessOrderDemo {
    public static void main(String[] args) {
        Map<String, Integer> map = new LinkedHashMap<>(16, 0.75f, true);
        map.put("A", 1);
        map.put("B", 2);
        map.put("C", 3);
        System.out.println("After puts: " + map.keySet());

        map.get("A");
        System.out.println("After get(A): " + map.keySet());

        map.get("B");
        System.out.println("After get(B): " + map.keySet());
    }
}
```

### Output

```
After puts: [A, B, C]
After get(A): [B, C, A]
After get(B): [C, A, B]
```

### Dry Run

| Step | Operation | key order (LRU first) |
|------|-----------|------------------------|
| 1–3 | put A, B, C | [A, B, C] |
| 4 | get("A") | A moves to end → [B, C, A] |
| 5 | get("B") | B moves to end → [C, A, B] |

### Complexity

| Operation | Complexity |
|-----------|------------|
| get (and reorder) | O(1) |
| put (and reorder) | O(1) |

---

For **sorted by key**, use **TreeMap**. See **[15_TreeMap.md](15_TreeMap.md)**.
