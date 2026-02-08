# Java Collections Framework — Overview

This folder contains detailed notes on the **Java Collections Framework**. Use this file as the central index and high-level reference.

---

## What is the Java Collections Framework?

The Java Collections Framework (JCF) is a unified architecture for representing and manipulating **collections** of objects. It provides:

- **Interfaces**: Contracts for list, set, queue, map, etc.
- **Implementations**: Concrete classes (ArrayList, HashSet, HashMap, etc.)
- **Algorithms**: Sorting, searching, shuffling (via `Collections` utility class)

All reside under `java.util` package.

---

## Hierarchy at a Glance

```
Iterable
  └── Collection
        ├── List     → ArrayList, LinkedList, Vector, Stack
        ├── Set      → HashSet, LinkedHashSet, TreeSet
        └── Queue    → LinkedList, PriorityQueue, ArrayDeque
              └── Deque → ArrayDeque, LinkedList

Map (separate from Collection)
  ├── HashMap, LinkedHashMap
  ├── TreeMap
  └── Hashtable (legacy)
```

---

## Quick Reference: Which Collection to Use?

| Need | Use |
|------|-----|
| Ordered, index-based access | **ArrayList** |
| Frequent insert/remove at head/tail | **LinkedList** or **ArrayDeque** |
| No duplicates, unordered | **HashSet** |
| No duplicates, insertion order | **LinkedHashSet** |
| No duplicates, sorted | **TreeSet** |
| FIFO / LIFO queue | **ArrayDeque** or **LinkedList** |
| Priority-based processing | **PriorityQueue** |
| Key–value pairs, fast lookup | **HashMap** |
| Key–value, insertion order | **LinkedHashMap** |
| Key–value, sorted by keys | **TreeMap** |

---

## Document Index

| # | File | Topic |
|---|------|--------|
| 1 | [01_List_Interface.md](01_List_Interface.md) | List interface |
| 2 | [02_ArrayList.md](02_ArrayList.md) | ArrayList |
| 3 | [03_LinkedList.md](03_LinkedList.md) | LinkedList |
| 4 | [04_Vector_Stack.md](04_Vector_Stack.md) | Vector & Stack |
| 5 | [05_Set_Interface.md](05_Set_Interface.md) | Set interface |
| 6 | [06_HashSet.md](06_HashSet.md) | HashSet |
| 7 | [07_LinkedHashSet.md](07_LinkedHashSet.md) | LinkedHashSet |
| 8 | [08_TreeSet.md](08_TreeSet.md) | TreeSet |
| 9 | [09_Queue_Interface.md](09_Queue_Interface.md) | Queue & Deque |
| 10 | [10_PriorityQueue.md](10_PriorityQueue.md) | PriorityQueue |
| 11 | [11_ArrayDeque.md](11_ArrayDeque.md) | ArrayDeque |
| 12 | [12_Map_Interface.md](12_Map_Interface.md) | Map interface |
| 13 | [13_HashMap.md](13_HashMap.md) | HashMap |
| 14 | [14_LinkedHashMap.md](14_LinkedHashMap.md) | LinkedHashMap |
| 15 | [15_TreeMap.md](15_TreeMap.md) | TreeMap |
| 16 | [16_Iterators_Comparable_Comparator.md](16_Iterators_Comparable_Comparator.md) | Iterators, Comparable, Comparator |
| 17 | [17_Collections_Utility_Class.md](17_Collections_Utility_Class.md) | Collections utility class |

---

## Key Concepts

- **Generics**: All modern collections use generics, e.g. `List<String>`, `Map<Integer, String>`.
- **No primitives**: Use wrapper types (`Integer`, `Long`, etc.) or boxed types; for performance consider specialized libraries if needed.
- **Thread safety**: Most implementations are **not** thread-safe. Use `Collections.synchronized*()` or `java.util.concurrent.*` for concurrent access.
- **Nulls**: HashSet/HashMap allow one `null` key/element; TreeSet/TreeMap do **not** allow `null` (ordering).

---

## Reference Image: Java Collections Hierarchy (from the Internet)

*Source: [Wikimedia Commons](https://commons.wikimedia.org/wiki/File:Java.util.Collection_hierarchy.svg) — Java.util.Collection class and interface hierarchy (CC BY-SA 4.0).*

![Java Collections Framework Hierarchy](https://upload.wikimedia.org/wikipedia/commons/a/ab/Java.util.Collection_hierarchy.svg)

*Alternative PNG (if SVG doesn’t render):*

![Java Collections Hierarchy (PNG)](https://upload.wikimedia.org/wikipedia/commons/thumb/a/ab/Java.util.Collection_hierarchy.svg/800px-Java.util.Collection_hierarchy.svg.png)

*Another reference — implementations overview: [CodeJava – Collections Framework Overview](https://www.codejava.net/java-core/collections/overview-of-java-collections-framework-api-uml-diagram) (diagram on page).*

---

## Diagram: Collections Hierarchy (Mermaid)

```mermaid
flowchart TB
    subgraph Interfaces
        Iterable
        Collection
        List
        Set
        Queue
        Deque
        Map
    end
    Iterable --> Collection
    Collection --> List
    Collection --> Set
    Collection --> Queue
    Queue --> Deque
    List --> ArrayList
    List --> LinkedList
    List --> Vector
    Set --> HashSet
    Set --> LinkedHashSet
    Set --> TreeSet
    Queue --> PriorityQueue
    Deque --> ArrayDeque
    Map --> HashMap
    Map --> LinkedHashMap
    Map --> TreeMap
```

---

## Example 1: Choosing the Right Collection (List vs Set)

**Scenario**: Store student names for roll call (duplicates allowed) vs store unique student IDs (no duplicates).

### Full Code

```java
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class CollectionChoiceDemo {
    public static void main(String[] args) {
        // LIST: Roll call — same name can appear (present multiple times)
        List<String> rollCall = new ArrayList<>();
        rollCall.add("Alice");
        rollCall.add("Bob");
        rollCall.add("Alice");  // duplicate allowed
        System.out.println("Roll Call (List): " + rollCall);
        System.out.println("Size: " + rollCall.size());
        System.out.println("Second entry: " + rollCall.get(1));

        // SET: Unique student IDs — no duplicates
        Set<Integer> studentIds = new HashSet<>();
        studentIds.add(101);
        studentIds.add(102);
        studentIds.add(101);  // duplicate ignored
        System.out.println("\nStudent IDs (Set): " + studentIds);
        System.out.println("Size: " + studentIds.size());
        System.out.println("Contains 102? " + studentIds.contains(102));
    }
}
```

### Output

```
Roll Call (List): [Alice, Bob, Alice]
Size: 3
Second entry: Bob

Student IDs (Set): [101, 102]
Size: 2
Contains 102? true
```

### Dry Run (List)

| Step | Operation | rollCall state | size |
|------|-----------|----------------|------|
| 1 | `add("Alice")` | [Alice] | 1 |
| 2 | `add("Bob")` | [Alice, Bob] | 2 |
| 3 | `add("Alice")` | [Alice, Bob, Alice] | 3 |
| 4 | `get(1)` | — | returns "Bob" |

### Dry Run (Set)

| Step | Operation | studentIds state | size |
|------|-----------|------------------|------|
| 1 | `add(101)` | {101} | 1 |
| 2 | `add(102)` | {101, 102} | 2 |
| 3 | `add(101)` | {101, 102} (no change) | 2 |

### Complexity

| Operation | List (ArrayList) | Set (HashSet) |
|-----------|------------------|---------------|
| add | O(1) amortized | O(1) average |
| get(index) | O(1) | N/A |
| contains | O(n) | O(1) average |
| size | O(1) | O(1) |

---

## Example 2: List for Index Access vs Map for Key-Value Lookup

**Scenario**: Store product names by index (catalog order) vs store product price by product ID (key).

### Full Code

```java
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ListVsMapDemo {
    public static void main(String[] args) {
        // LIST: Catalog order — access by position (index)
        List<String> catalog = new ArrayList<>();
        catalog.add("Laptop");
        catalog.add("Phone");
        catalog.add("Tablet");
        System.out.println("Catalog[0]: " + catalog.get(0));
        System.out.println("Catalog[2]: " + catalog.get(2));

        // MAP: Product ID → Price — access by key
        Map<String, Double> prices = new HashMap<>();
        prices.put("P001", 999.99);
        prices.put("P002", 499.99);
        prices.put("P003", 299.99);
        System.out.println("\nPrice of P002: " + prices.get("P002"));
        System.out.println("Price of P001: " + prices.get("P001"));
    }
}
```

### Output

```
Catalog[0]: Laptop
Catalog[2]: Tablet

Price of P002: 499.99
Price of P001: 999.99
```

### Dry Run (Map)

| Step | Operation | prices state |
|------|-----------|--------------|
| 1 | `put("P001", 999.99)` | {P001 → 999.99} |
| 2 | `put("P002", 499.99)` | {P001 → 999.99, P002 → 499.99} |
| 3 | `put("P003", 299.99)` | {P001 → 999.99, P002 → 499.99, P003 → 299.99} |
| 4 | `get("P002")` | returns 499.99 |

### Complexity

| Operation | List (get by index) | Map (get by key) |
|-----------|---------------------|------------------|
| get | O(1) | O(1) average |
| put/add | O(1) amortized / O(n) at index | O(1) average |

---

Start from this overview, then open the specific `.md` file for the collection you need.
