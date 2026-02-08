# Map Interface

**Map** is **not** a subinterface of **Collection**. It represents a **key–value** mapping: each key maps to at most one value. Keys are unique; values can repeat.

---

## Reference Image: Map (from the Internet)

*Map is separate from Collection; key–value pairs — see: [Oracle Map API](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/Map.html) | [Wikimedia – Java Collection hierarchy](https://commons.wikimedia.org/wiki/File:Java.util.Collection_hierarchy.svg) (Map interfaces at bottom)*

---

## Package & Declaration

```java
import java.util.Map;

Map<K, V> map;  // K = key type, V = value type
```

---

## Key Characteristics

| Property | Description |
|----------|-------------|
| **Keys** | Unique; one key maps to one value |
| **Values** | Can be duplicated |
| **Order** | Depends on implementation |
| **Null** | Depends on implementation (HashMap: one null key; TreeMap: no null key) |

---

## Core Methods

| Method | Description |
|--------|-------------|
| `put(K key, V value)` | Associate key with value; returns previous value or null |
| `get(Object key)` | Value for key, or null if absent |
| `getOrDefault(Object key, V defaultValue)` | Value or default |
| `remove(Object key)` | Remove mapping; return value |
| `containsKey(Object key)` | true if key exists |
| `containsValue(Object value)` | true if value exists (O(n) in most impls) |
| `keySet()` | Set view of keys |
| `values()` | Collection view of values |
| `entrySet()` | Set of Map.Entry<K,V> (key–value pairs) |
| `size()`, `isEmpty()`, `clear()` | Standard operations |

---

## Views

- **keySet()**: all keys (Set).
- **values()**: all values (Collection, may have duplicates).
- **entrySet()**: all entries (Set of Map.Entry). Use for iterating over key–value pairs.

```java
for (Map.Entry<String, Integer> e : map.entrySet()) {
    System.out.println(e.getKey() + " -> " + e.getValue());
}
```

---

## Implementations

| Class | Order | Null key | Use Case |
|-------|--------|----------|----------|
| **HashMap** | Unordered | One null | Default; fast get/put |
| **LinkedHashMap** | Insertion (or access) order | One null | Predictable iteration order |
| **TreeMap** | Sorted by keys | No null | Sorted map, range queries |
| **Hashtable** | Unordered | No null | Legacy; thread-safe; prefer ConcurrentHashMap |

---

---

## Diagram: Map Key–Value Pairs

```
Map<String, Integer> ages:
  Key     →  Value
  "Alice" →  26
  "Bob"   →  30
  "Charlie" → 25

put("Alice", 26) overwrites previous value for "Alice".
get("Alice") → 26
keySet() → {"Alice", "Bob", "Charlie"}
values() → [26, 30, 25]
entrySet() → [Entry(Alice,26), Entry(Bob,30), Entry(Charlie,25)]
```

---

## Example 1: put Returns Previous Value; get/getOrDefault

**Explanation**: put(key, value) associates key with value and returns the previous value (or null). get(key) returns value or null; getOrDefault(key, default) returns value or default. Keys are unique.

### Full Code

```java
import java.util.HashMap;
import java.util.Map;

public class MapPutGetDemo {
    public static void main(String[] args) {
        Map<String, Integer> ages = new HashMap<>();
        Integer prev1 = ages.put("Alice", 25);
        Integer prev2 = ages.put("Bob", 30);
        Integer prev3 = ages.put("Alice", 26);
        System.out.println("put returned: " + prev1 + ", " + prev2 + ", " + prev3);

        System.out.println("get(\"Alice\"): " + ages.get("Alice"));
        System.out.println("getOrDefault(\"Charlie\", 0): " + ages.getOrDefault("Charlie", 0));

        ages.remove("Bob");
        System.out.println("After remove Bob: " + ages);
    }
}
```

### Output

```
put returned: null, null, 25
get("Alice"): 26
getOrDefault("Charlie", 0): 0
After remove Bob: {Alice=26}
```

### Dry Run

| Step | Operation | ages | put() return |
|------|-----------|------|--------------|
| 1 | put("Alice", 25) | {Alice=25} | null |
| 2 | put("Bob", 30) | {Alice=25, Bob=30} | null |
| 3 | put("Alice", 26) | {Alice=26, Bob=30} | 25 (overwritten) |
| 4 | get("Alice") | — | 26 |
| 5 | getOrDefault("Charlie", 0) | — | 0 (key absent) |
| 6 | remove("Bob") | {Alice=26} | 30 |

### Complexity (HashMap)

| Operation | Complexity |
|-----------|------------|
| put, get, remove, containsKey | O(1) average |
| containsValue | O(n) |

---

## Example 2: Iterating with entrySet, keySet, values

**Explanation**: entrySet() returns Set of Map.Entry for key–value pairs; keySet() returns keys; values() returns values (may have duplicates). Iteration order depends on implementation (HashMap: unordered).

### Full Code

```java
import java.util.HashMap;
import java.util.Map;

public class MapIterationDemo {
    public static void main(String[] args) {
        Map<String, Integer> map = new HashMap<>();
        map.put("Apple", 10);
        map.put("Banana", 20);
        map.put("Cherry", 30);

        System.out.println("entrySet():");
        for (Map.Entry<String, Integer> e : map.entrySet()) {
            System.out.println("  " + e.getKey() + " -> " + e.getValue());
        }
        System.out.println("keySet(): " + map.keySet());
        System.out.println("values(): " + map.values());
    }
}
```

### Output (order may vary)

```
entrySet():
  Apple -> 10
  Banana -> 20
  Cherry -> 30
keySet(): [Apple, Banana, Cherry]
values(): [10, 20, 30]
```

### Dry Run

| Step | map | entrySet() iteration |
|------|-----|------------------------|
| 1 | {Apple=10, Banana=20, Cherry=30} | (Apple,10), (Banana,20), (Cherry,30) |

### Complexity

| Operation | Complexity |
|-----------|------------|
| entrySet() / keySet() / values() | O(1) to get view |
| Iteration over n entries | O(n) |

---

See **[13_HashMap.md](13_HashMap.md)**, **[14_LinkedHashMap.md](14_LinkedHashMap.md)**, and **[15_TreeMap.md](15_TreeMap.md)** for implementation details.
