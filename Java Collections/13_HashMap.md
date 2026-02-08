# HashMap

**HashMap** is a hash-table-based implementation of **Map**. It stores key–value pairs with **no guaranteed order**. get/put/remove are O(1) on average. Keys must have correct **hashCode()** and **equals()**.

---

## Declaration & Creation

```java
import java.util.HashMap;
import java.util.Map;

Map<String, Integer> map = new HashMap<>();
HashMap<Integer, String> concrete = new HashMap<>();
HashMap<String, Double> withCapacity = new HashMap<>(100);
HashMap<String, Integer> fromMap = new HashMap<>(otherMap);
```

---

## Reference Image: HashMap (from the Internet)

*Internal structure (buckets, hash, collision handling) — see diagram on: [Oracle HashMap API](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/HashMap.html) | [How HashMap works (FreeCodeCamp)](https://www.freecodecamp.org/news/how-java-hashmaps-work-internal-mechanics-explained/) | [HashMap internally (Medium, with diagrams)](https://medium.com/@sunil17bbmp/how-hashmap-works-internally-in-java-8-and-beyond-with-diagrams-991da13ea41f)*

![HashMap internal structure (conceptual)](https://upload.wikimedia.org/wikipedia/commons/thumb/7/7d/Hash_table_3_1_1_0_1_0_0_SP.svg/600px-Hash_table_3_1_1_0_1_0_0_SP.svg.png)

*Above: Generic hash table with chaining (source: [Wikimedia Commons – Hash table](https://commons.wikimedia.org/wiki/File:Hash_table_3_1_1_0_1_0_0_SP.svg), CC BY-SA 3.0). HashMap in Java uses a similar bucket + chain (and tree when many collisions) structure.*

---

## Internal Structure

- **Hash table**: array of buckets; each bucket can hold a linked list or tree (for many collisions).
- **Key** is hashed to a bucket; **value** is stored with the key.
- **Order**: not guaranteed; may change when the table is resized.

---

## Time Complexity (Average)

| Operation | Complexity |
|-----------|------------|
| `get(key)` | O(1) |
| `put(key, value)` | O(1) |
| `remove(key)` | O(1) |
| `containsKey(key)` | O(1) |
| `containsValue(value)` | O(n) |
| Iteration | O(capacity + size) |

---

## Common Operations

```java
HashMap<String, Integer> map = new HashMap<>();
map.put("Alice", 25);
map.put("Bob", 30);
int age = map.get("Alice");           // 25
int orDefault = map.getOrDefault("Charlie", 0);  // 0
map.put("Alice", 26);                 // overwrite
map.remove("Bob");
boolean has = map.containsKey("Alice");
int size = map.size();
map.clear();
```

---

## Null Key and Null Values

- **One null key** is allowed; it maps to one value.
- **Multiple null values** are allowed.

---

## hashCode and equals (Keys)

For custom key types, override **hashCode()** and **equals()** consistently:

- If `a.equals(b)` then `a.hashCode() == b.hashCode()`.
- Keys that are equal must have the same hash code.

---

## Iteration

```java
for (String key : map.keySet()) {
    System.out.println(key + " -> " + map.get(key));
}
for (Map.Entry<String, Integer> e : map.entrySet()) {
    System.out.println(e.getKey() + " -> " + e.getValue());
}
```

---

## When to Use

- Need **key–value** storage with fast lookup/insert/delete.
- Order does not matter.
- Default choice for a general-purpose map.

For **insertion order**, use **LinkedHashMap**. For **sorted keys**, use **TreeMap**. See **[14_LinkedHashMap.md](14_LinkedHashMap.md)** and **[15_TreeMap.md](15_TreeMap.md)**.

---

## Diagram: HashMap Internal (Conceptual)

```
Buckets (hash table):
  [0]: null
  [1]: ["Alice"→25] → null
  [2]: ["Bob"→30] → ["Charlie"→35] → null  (collision chain)
  ...
  [n]: null

hashCode("Alice") % capacity → bucket index
get("Alice"): go to bucket, then equals() along chain
```

---

## Example 1: HashMap — put/get/remove and Overwrite

**Explanation**: HashMap stores key–value pairs; put with same key overwrites value. get/put/remove are O(1) on average. One null key allowed; multiple null values allowed.

### Full Code

```java
import java.util.HashMap;
import java.util.Map;

public class HashMapDemo {
    public static void main(String[] args) {
        Map<String, Integer> map = new HashMap<>();
        map.put("Alice", 25);
        map.put("Bob", 30);
        map.put("Charlie", 35);
        System.out.println("Initial: " + map);

        map.put("Alice", 26);
        System.out.println("After put(Alice, 26): " + map);

        int age = map.get("Alice");
        System.out.println("get(Alice): " + age);

        map.remove("Bob");
        System.out.println("After remove(Bob): " + map);
        System.out.println("containsKey(Bob): " + map.containsKey("Bob"));
    }
}
```

### Output

```
Initial: {Alice=25, Bob=30, Charlie=35}
After put(Alice, 26): {Alice=26, Bob=30, Charlie=35}
get(Alice): 26
After remove(Bob): {Alice=26, Charlie=35}
containsKey(Bob): false
```

### Dry Run

| Step | Operation | map |
|------|-----------|-----|
| 1–3 | put Alice, Bob, Charlie | {Alice=25, Bob=30, Charlie=35} |
| 4 | put("Alice", 26) | {Alice=26, Bob=30, Charlie=35} |
| 5 | get("Alice") | returns 26 |
| 6 | remove("Bob") | {Alice=26, Charlie=35} |

### Complexity

| Operation | Complexity |
|-----------|------------|
| put, get, remove, containsKey | O(1) average |
| containsValue | O(n) |

---

## Example 2: Word Frequency Counter Using HashMap

**Explanation**: Count frequency of each word in a list. For each word, put(word, getOrDefault(word, 0) + 1). HashMap gives O(1) lookup/update per word; total O(n).

### Full Code

```java
import java.util.HashMap;
import java.util.Map;
import java.util.Arrays;
import java.util.List;

public class HashMapFrequencyDemo {
    public static void main(String[] args) {
        List<String> words = Arrays.asList("apple", "banana", "apple", "cherry", "banana", "apple");
        Map<String, Integer> freq = new HashMap<>();
        for (String w : words) {
            freq.put(w, freq.getOrDefault(w, 0) + 1);
        }
        System.out.println("Word frequencies: " + freq);
    }
}
```

### Output

```
Word frequencies: {apple=3, banana=2, cherry=1}
```

### Dry Run

| Step | Word | freq before | freq after |
|------|------|-------------|------------|
| 1 | "apple" | {} | {apple=1} |
| 2 | "banana" | {apple=1} | {apple=1, banana=1} |
| 3 | "apple" | {apple=1, banana=1} | {apple=2, banana=1} |
| 4 | "cherry" | {apple=2, banana=1} | {apple=2, banana=1, cherry=1} |
| 5 | "banana" | ... | {apple=2, banana=2, cherry=1} |
| 6 | "apple" | ... | {apple=3, banana=2, cherry=1} |

### Complexity

| Operation | Complexity |
|-----------|------------|
| Per word (getOrDefault + put) | O(1) average |
| Total for n words | O(n) |

---

For **insertion order**, use **LinkedHashMap**. For **sorted keys**, use **TreeMap**. See **[14_LinkedHashMap.md](14_LinkedHashMap.md)** and **[15_TreeMap.md](15_TreeMap.md)**.
