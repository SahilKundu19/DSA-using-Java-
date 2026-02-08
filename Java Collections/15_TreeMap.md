# TreeMap

**TreeMap** is a **red-black tree** implementation of **Map**. Entries are stored in **sorted order by key** (natural order or a custom **Comparator**). No null keys.

---

## Declaration & Creation

```java
import java.util.TreeMap;
import java.util.Map;
import java.util.Comparator;

Map<String, Integer> map = new TreeMap<>();                    // natural order
TreeMap<Integer, String> nums = new TreeMap<>();
TreeMap<Person, String> byAge = new TreeMap<>(Comparator.comparingInt(Person::getAge));
TreeMap<String, Integer> reverse = new TreeMap<>(Comparator.reverseOrder());
```

---

## Reference Image: TreeMap (from the Internet)

*Red-black tree by key — see: [Oracle TreeMap API](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/TreeMap.html) | [Red-black tree (Wikimedia)](https://commons.wikimedia.org/wiki/File:Red-black_tree_example.svg)*

![Red-black tree (TreeMap structure)](https://upload.wikimedia.org/wikipedia/commons/thumb/6/66/Red-black_tree_example.svg/400px-Red-black_tree_example.svg.png)

*Above: Red-black tree (TreeMap uses this structure). Source: [Wikimedia Commons](https://commons.wikimedia.org/wiki/File:Red-black_tree_example.svg), CC BY-SA 3.0.*

---

## Internal Structure

- **Red-black tree** keyed by keys; values stored with keys.
- In-order traversal gives keys in sorted order.
- Range operations (subMap, headMap, tailMap) are O(log n) to find bounds.

---

## Time Complexity

| Operation | Complexity |
|-----------|------------|
| `get(key)` | O(log n) |
| `put(key, value)` | O(log n) |
| `remove(key)` | O(log n) |
| `containsKey(key)` | O(log n) |
| `firstKey()` / `lastKey()` | O(log n) |
| `ceilingKey(k)` / `floorKey(k)` | O(log n) |
| Iteration (in order) | O(n) |

---

## Ordering

- **Natural order**: keys must implement **Comparable** (e.g. Integer, String).
- **Custom order**: pass a **Comparator** to the constructor.

```java
TreeMap<String, Integer> map = new TreeMap<>();
map.put("Charlie", 3);
map.put("Alice", 1);
map.put("Bob", 2);
System.out.println(map);  // {Alice=1, Bob=2, Charlie=3}
System.out.println(map.firstKey());  // Alice
System.out.println(map.lastKey());   // Charlie
```

---

## NavigableMap Methods

TreeMap implements **NavigableMap**; useful methods:

| Method | Description |
|--------|-------------|
| `firstKey()` / `lastKey()` | Smallest / largest key |
| `ceilingKey(k)` | Smallest key ≥ k |
| `floorKey(k)` | Largest key ≤ k |
| `higherKey(k)` | Smallest key > k |
| `lowerKey(k)` | Largest key < k |
| `headMap(toExclusive)` | View of entries with key < to |
| `tailMap(fromInclusive)` | View of entries with key ≥ from |
| `subMap(from, to)` | View [from, to) |

---

## Null Key

- **Null key** is **not** allowed (ordering cannot be defined).
- **Null values** are allowed.

---

## When to Use

- Need a **sorted map** or **range queries** (e.g. "all keys between 10 and 20").
- Willing to pay O(log n) for get/put/remove in exchange for ordering.

For unordered key–value storage, use **HashMap** or **LinkedHashMap**. See **[13_HashMap.md](13_HashMap.md)** and **[14_LinkedHashMap.md](14_LinkedHashMap.md)**.

---

## Diagram: TreeMap (Red-Black Tree by Key)

```
         [Bob=2]
        /       \
   [Alice=1]   [Charlie=3]
   (sorted by key: Alice < Bob < Charlie)
firstKey() → Alice, lastKey() → Charlie
ceilingKey("Banana") → Bob, floorKey("Banana") → Alice
```

---

## Example 1: Sorted Map and NavigableMap Methods

**Explanation**: TreeMap keeps entries sorted by key (natural order). firstKey()/lastKey() give min/max key; ceilingKey(k)/floorKey(k) give smallest key ≥ k / largest key ≤ k. get/put/remove are O(log n).

### Full Code

```java
import java.util.TreeMap;
import java.util.Map;

public class TreeMapDemo {
    public static void main(String[] args) {
        Map<String, Integer> map = new TreeMap<>();
        map.put("Charlie", 3);
        map.put("Alice", 1);
        map.put("Bob", 2);
        System.out.println("TreeMap (sorted by key): " + map);

        TreeMap<String, Integer> tree = (TreeMap<String, Integer>) map;
        System.out.println("firstKey(): " + tree.firstKey());
        System.out.println("lastKey(): " + tree.lastKey());
        System.out.println("ceilingKey(\"Banana\"): " + tree.ceilingKey("Banana"));
        System.out.println("floorKey(\"Banana\"): " + tree.floorKey("Banana"));
    }
}
```

### Output

```
TreeMap (sorted by key): {Alice=1, Bob=2, Charlie=3}
firstKey(): Alice
lastKey(): Charlie
ceilingKey("Banana"): Bob
floorKey("Banana"): Alice
```

### Dry Run

| Step | Operation | map (sorted by key) |
|------|-----------|----------------------|
| 1–3 | put Charlie, Alice, Bob | {Alice=1, Bob=2, Charlie=3} |
| 4 | firstKey() | "Alice" |
| 5 | lastKey() | "Charlie" |
| 6 | ceilingKey("Banana") | "Bob" (smallest key ≥ "Banana") |
| 7 | floorKey("Banana") | "Alice" (largest key ≤ "Banana") |

### Complexity

| Operation | Complexity |
|-----------|------------|
| put, get, remove | O(log n) |
| firstKey(), lastKey(), ceilingKey(), floorKey() | O(log n) |
| Iteration (in order) | O(n) |

---

## Example 2: Range Views — subMap, headMap, tailMap

**Explanation**: subMap(from, to) returns a view of entries with key in [from, to). headMap(to) gives keys < to; tailMap(from) gives keys ≥ from. Changes to the view reflect in the original map.

### Full Code

```java
import java.util.TreeMap;
import java.util.Map;

public class TreeMapRangeDemo {
    public static void main(String[] args) {
        TreeMap<Integer, String> map = new TreeMap<>();
        map.put(10, "Ten");
        map.put(20, "Twenty");
        map.put(30, "Thirty");
        map.put(40, "Forty");
        map.put(50, "Fifty");
        System.out.println("Full map: " + map);

        Map<Integer, String> sub = map.subMap(20, 40);
        System.out.println("subMap(20, 40): " + sub);

        Map<Integer, String> head = map.headMap(30);
        System.out.println("headMap(30): " + head);

        Map<Integer, String> tail = map.tailMap(30);
        System.out.println("tailMap(30): " + tail);
    }
}
```

### Output

```
Full map: {10=Ten, 20=Twenty, 30=Thirty, 40=Forty, 50=Fifty}
subMap(20, 40): {20=Twenty, 30=Thirty}
headMap(30): {10=Ten, 20=Twenty}
tailMap(30): {30=Thirty, 40=Forty, 50=Fifty}
```

### Dry Run

| View | Range | Entries |
|------|--------|---------|
| subMap(20, 40) | 20 ≤ key < 40 | {20=Twenty, 30=Thirty} |
| headMap(30) | key < 30 | {10=Ten, 20=Twenty} |
| tailMap(30) | key ≥ 30 | {30=Thirty, 40=Forty, 50=Fifty} |

### Complexity

| Operation | Complexity |
|-----------|------------|
| subMap/headMap/tailMap | O(log n) to establish bounds |
| Operations on view | O(log n) per operation |

---

For unordered key–value storage, use **HashMap** or **LinkedHashMap**. See **[13_HashMap.md](13_HashMap.md)** and **[14_LinkedHashMap.md](14_LinkedHashMap.md)**.
