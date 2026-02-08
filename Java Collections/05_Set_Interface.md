# Set Interface

The **Set** interface extends **Collection** and represents a **collection of unique elements** — no duplicates. It does **not** add new methods beyond Collection; it enforces the "no duplicates" contract.

---

## Reference Image: Set (from the Internet)

*Set is part of the Collection hierarchy — see full hierarchy: [Wikimedia – Java Collection hierarchy](https://commons.wikimedia.org/wiki/File:Java.util.Collection_hierarchy.svg) | [Oracle Set API](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/Set.html)*

---

## Package & Declaration

```java
import java.util.Set;

Set<E> set;  // E = element type
```

---

## Key Characteristics

| Property | Description |
|----------|-------------|
| **Duplicates** | Not allowed; adding a duplicate has no effect |
| **Order** | Depends on implementation (unordered, insertion order, or sorted) |
| **Null** | Depends on implementation (HashSet: one null; TreeSet: no null) |

---

## Common Methods (from Collection)

| Method | Description |
|--------|-------------|
| `add(E e)` | Add element; returns false if already present |
| `remove(Object o)` | Remove element |
| `contains(Object o)` | true if element is in set |
| `size()`, `isEmpty()`, `clear()` | Standard collection operations |
| `iterator()` | Iterate over elements |

---

## Implementations

| Class | Order | Null | Use Case |
|-------|--------|------|----------|
| **HashSet** | Unordered | One null | Default; fast add/contains/remove |
| **LinkedHashSet** | Insertion order | One null | Uniqueness + predictable iteration order |
| **TreeSet** | Sorted (natural or Comparator) | No null | Sorted set, range queries |

---

---

## Example 1: Set Enforces Uniqueness — add Returns false for Duplicates

**Explanation**: Set does not allow duplicates. add(e) returns true if the element was added, false if it was already present. We use HashSet (unordered); size stays 2 after adding "Apple" twice.

### Full Code

```java
import java.util.HashSet;
import java.util.Set;

public class SetUniquenessDemo {
    public static void main(String[] args) {
        Set<String> set = new HashSet<>();
        System.out.println("add(\"Apple\"): " + set.add("Apple"));
        System.out.println("add(\"Banana\"): " + set.add("Banana"));
        System.out.println("add(\"Apple\") again: " + set.add("Apple"));
        System.out.println("Set: " + set + ", size: " + set.size());

        System.out.println("contains(\"Banana\"): " + set.contains("Banana"));
        System.out.println("remove(\"Apple\"): " + set.remove("Apple"));
        System.out.println("After remove: " + set);
    }
}
```

### Output

```
add("Apple"): true
add("Banana"): true
add("Apple") again: false
Set: [Apple, Banana], size: 2
contains("Banana"): true
remove("Apple"): true
After remove: [Banana]
```

### Dry Run

| Step | Operation | set | add() return | size |
|------|-----------|-----|--------------|------|
| 1 | add("Apple") | [Apple] | true | 1 |
| 2 | add("Banana") | [Apple, Banana] | true | 2 |
| 3 | add("Apple") | [Apple, Banana] | false (duplicate) | 2 |
| 4 | remove("Apple") | [Banana] | — | 1 |

### Complexity (HashSet)

| Operation | Complexity |
|-----------|------------|
| add(e) | O(1) average |
| contains(o) | O(1) average |
| remove(o) | O(1) average |

---

## Example 2: Set vs List — Removing Duplicates from a List

**Explanation**: Converting a List to a Set removes duplicates (order may change with HashSet). We show list with duplicates → set (unique) → optionally back to list.

### Full Code

```java
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

public class SetRemoveDuplicatesDemo {
    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>();
        list.add(3);
        list.add(1);
        list.add(2);
        list.add(1);
        list.add(3);
        System.out.println("List with duplicates: " + list);

        Set<Integer> uniqueSet = new HashSet<>(list);
        System.out.println("HashSet (unique, unordered): " + uniqueSet);

        Set<Integer> uniqueOrdered = new LinkedHashSet<>(list);
        System.out.println("LinkedHashSet (unique, insertion order): " + uniqueOrdered);
    }
}
```

### Output

```
List with duplicates: [3, 1, 2, 1, 3]
HashSet (unique, unordered): [1, 2, 3]
LinkedHashSet (unique, insertion order): [3, 1, 2]
```

### Dry Run

| Step | list | HashSet(list) | LinkedHashSet(list) |
|------|------|---------------|----------------------|
| 1 | [3, 1, 2, 1, 3] | — | — |
| 2 | — | {3, 1, 2} (order not guaranteed) | — |
| 3 | — | — | {3, 1, 2} (insertion order) |

### Complexity

| Operation | Complexity |
|-----------|------------|
| new HashSet(list) | O(n) |
| new LinkedHashSet(list) | O(n) |

---

See **[06_HashSet.md](06_HashSet.md)**, **[07_LinkedHashSet.md](07_LinkedHashSet.md)**, and **[08_TreeSet.md](08_TreeSet.md)** for implementation details.
